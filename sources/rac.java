// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rac extends fg9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ wac e;

    public rac(wac wacVar) {
        this.e = wacVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        gg9 gg9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = gg9Var.canScrollVertically(-1);
        t68.a(new z62(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        gg9Var.A0(0);
    }

    @Override // lg9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TextPaint textPaint;
        TextPaint textPaint2;
        String str;
        TLRPC.Message message;
        int i2;
        TLRPC.Message message2;
        long j;
        CharSequence replace;
        CharSequence m;
        TLRPC.Chat M0;
        String str2;
        ArrayList arrayList = this.c;
        sac sacVar = (sac) arrayList.get(i);
        vac vacVar = (vac) hh9Var.a;
        boolean z = i < arrayList.size() - 1;
        vacVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = sacVar.a;
        vacVar.c = z;
        wac wacVar = vacVar.y;
        int i3 = wacVar.a;
        TextPaint textPaint3 = wacVar.o0;
        boolean z2 = wacVar.c;
        boolean z3 = wacVar.d;
        TextPaint textPaint4 = wacVar.p0;
        long j2 = wacVar.b;
        TextPaint textPaint5 = wacVar.n0;
        cyb cybVar = wacVar.e;
        oj7 s1 = oj7.s1(i3);
        mf0 mf0Var = vacVar.a;
        mf0Var.setAnimatedEmojiDrawable(null);
        mf0Var.c();
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        mf0Var.setRoundRadius(0);
        int u0 = gyb.u0(gyb.s6, cybVar);
        mf0Var.setColorFilter(null);
        m2a m2aVar = sacVar.b;
        if (m2aVar != null) {
            String f = wacVar.f(m2aVar.a);
            db7 db7Var = m2aVar.d;
            TLRPC.Message message3 = db7Var != null ? db7Var.k : null;
            i2 = (int) m2aVar.f;
            vacVar.n = false;
            vacVar.r = m2aVar.b;
            ad0 ad0Var = new ad0((cyb) null);
            mf0Var.setRoundRadius(bm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (m2aVar.a == ilc.h(i3).e()) {
                ad0Var.f(22);
                ad0Var.p = 0.38f;
                mf0Var.setImageDrawable(ad0Var);
            } else {
                long j3 = m2aVar.a;
                if (j3 == 2666000) {
                    ad0Var.f(21);
                    ad0Var.p = 0.38f;
                    mf0Var.setImageDrawable(ad0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    ad0Var.o(X1);
                    mf0Var.g(X1, ad0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = ki6.M0(2131743542, null);
                if (z3) {
                    ad0 ad0Var2 = new ad0((cyb) null);
                    ad0Var2.f(1);
                    ad0Var2.p = 0.38f;
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    mf0Var.setImageDrawable(ad0Var2);
                } else {
                    mf0Var.setImageResource(R.drawable.other_chats);
                    mf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((db7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                vacVar.n = s1.p2(wacVar.b, 0L, null);
                vacVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                vacVar.n = s1.p2(wacVar.b, tL_forumTopic.id, null);
                vacVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = si3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    ad0 ad0Var3 = new ad0((cyb) null);
                    ad0Var3.o(X12);
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    mf0Var.g(X12, ad0Var3);
                    str = X12 instanceof TLRPC.User ? wlc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        mf0Var.setImageResource(R.drawable.msg_filled_general);
                        mf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            mf0Var.setAnimatedEmojiDrawable(qm.m(ilc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            mf0Var.setImageDrawable(ps4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        vacVar.s = sacVar.a() == wacVar.L;
        vacVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = gyb.A6;
        textPaint5.setColor(gyb.u0(i6, cybVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(gyb.p1(0.6f, gyb.u0(i6, cybVar)));
        int M = wacVar.J - bm.M(40.0f);
        String e1 = message2 != null ? ki6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        vacVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - bm.M(26.0f)) - vacVar.f.getWidth()) - bm.M(6.0f)) - (vacVar.n ? bm.M(18.0f) : 0)) - (vacVar.r ? bm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = wacVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                db7 db7Var2 = new db7(i3, message2, false, false);
                CharSequence charSequence2 = db7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = db7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !db7Var2.k.out) {
                    long C1 = db7.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = oj7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = wlc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = oj7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = ry3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(wacVar.M)) {
            if (wacVar.m(sacVar)) {
                CharSequence x1 = bm.x1(replace2, wacVar.M, cybVar);
                if (x1 != null) {
                    replace2 = x1;
                }
            } else {
                TLObject e = wacVar.e(sacVar);
                String p = e instanceof TLRPC.User ? wlc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(wacVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = wacVar.e(sacVar);
                    sb.append(e2 instanceof TLRPC.User ? wlc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder x12 = bm.x1(sb.toString(), wacVar.M, cybVar);
                    if (x12 != null) {
                        m = x12;
                    }
                }
            }
        }
        CharSequence m2 = ry3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        vacVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = vacVar.h;
        int measureText = M - (str4 != null ? ((int) wacVar.q0.measureText(str4)) + bm.M(22.0f) : 0);
        vacVar.e = nab.c(m, textPaint6, Math.max(1, measureText), alignment, bm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (vacVar.n && vacVar.w == null) {
            vacVar.w = vacVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (vacVar.r && vacVar.x == null) {
            vacVar.x = vacVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        vacVar.requestLayout();
        vacVar.invalidate();
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        vac vacVar = new vac(this.e, viewGroup.getContext());
        vacVar.setLayoutParams(new tg9(-1, -2));
        return new qf9(vacVar);
    }
}
