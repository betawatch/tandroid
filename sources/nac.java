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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nac extends cg9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ sac e;

    public nac(sac sacVar) {
        this.e = sacVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        dg9 dg9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = dg9Var.canScrollVertically(-1);
        q68.a(new z62(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        dg9Var.A0(0);
    }

    @Override // ig9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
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
        oac oacVar = (oac) arrayList.get(i);
        rac racVar = (rac) eh9Var.a;
        boolean z = i < arrayList.size() - 1;
        racVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = oacVar.a;
        racVar.c = z;
        sac sacVar = racVar.y;
        int i3 = sacVar.a;
        TextPaint textPaint3 = sacVar.o0;
        boolean z2 = sacVar.c;
        boolean z3 = sacVar.d;
        TextPaint textPaint4 = sacVar.p0;
        long j2 = sacVar.b;
        TextPaint textPaint5 = sacVar.n0;
        yxb yxbVar = sacVar.e;
        lj7 s1 = lj7.s1(i3);
        mf0 mf0Var = racVar.a;
        mf0Var.setAnimatedEmojiDrawable(null);
        mf0Var.c();
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        mf0Var.setRoundRadius(0);
        int u0 = cyb.u0(cyb.s6, yxbVar);
        mf0Var.setColorFilter(null);
        j2a j2aVar = oacVar.b;
        if (j2aVar != null) {
            String f = sacVar.f(j2aVar.a);
            ab7 ab7Var = j2aVar.d;
            TLRPC.Message message3 = ab7Var != null ? ab7Var.k : null;
            i2 = (int) j2aVar.f;
            racVar.n = false;
            racVar.r = j2aVar.b;
            ad0 ad0Var = new ad0((yxb) null);
            mf0Var.setRoundRadius(bm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (j2aVar.a == dlc.h(i3).e()) {
                ad0Var.f(22);
                ad0Var.p = 0.38f;
                mf0Var.setImageDrawable(ad0Var);
            } else {
                long j3 = j2aVar.a;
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
                String M02 = hi6.M0(2131743542, null);
                if (z3) {
                    ad0 ad0Var2 = new ad0((yxb) null);
                    ad0Var2.f(1);
                    ad0Var2.p = 0.38f;
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    mf0Var.setImageDrawable(ad0Var2);
                } else {
                    mf0Var.setImageResource(R.drawable.other_chats);
                    mf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((ab7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                racVar.n = s1.p2(sacVar.b, 0L, null);
                racVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                racVar.n = s1.p2(sacVar.b, tL_forumTopic.id, null);
                racVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = si3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    ad0 ad0Var3 = new ad0((yxb) null);
                    ad0Var3.o(X12);
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    mf0Var.g(X12, ad0Var3);
                    str = X12 instanceof TLRPC.User ? rlc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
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
                            mf0Var.setAnimatedEmojiDrawable(qm.m(dlc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            mf0Var.setImageDrawable(os4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        racVar.s = oacVar.a() == sacVar.L;
        racVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = cyb.A6;
        textPaint5.setColor(cyb.u0(i6, yxbVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(cyb.p1(0.6f, cyb.u0(i6, yxbVar)));
        int M = sacVar.J - bm.M(40.0f);
        String e1 = message2 != null ? hi6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        racVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - bm.M(26.0f)) - racVar.f.getWidth()) - bm.M(6.0f)) - (racVar.n ? bm.M(18.0f) : 0)) - (racVar.r ? bm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = sacVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                ab7 ab7Var2 = new ab7(i3, message2, false, false);
                CharSequence charSequence2 = ab7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = ab7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !ab7Var2.k.out) {
                    long C1 = ab7.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = lj7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = rlc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = lj7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = qy3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(sacVar.M)) {
            if (sacVar.m(oacVar)) {
                CharSequence x1 = bm.x1(replace2, sacVar.M, yxbVar);
                if (x1 != null) {
                    replace2 = x1;
                }
            } else {
                TLObject e = sacVar.e(oacVar);
                String p = e instanceof TLRPC.User ? rlc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(sacVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = sacVar.e(oacVar);
                    sb.append(e2 instanceof TLRPC.User ? rlc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder x12 = bm.x1(sb.toString(), sacVar.M, yxbVar);
                    if (x12 != null) {
                        m = x12;
                    }
                }
            }
        }
        CharSequence m2 = qy3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        racVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = racVar.h;
        int measureText = M - (str4 != null ? ((int) sacVar.q0.measureText(str4)) + bm.M(22.0f) : 0);
        racVar.e = kab.c(m, textPaint6, Math.max(1, measureText), alignment, bm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (racVar.n && racVar.w == null) {
            racVar.w = racVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (racVar.r && racVar.x == null) {
            racVar.x = racVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        racVar.requestLayout();
        racVar.invalidate();
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        rac racVar = new rac(this.e, viewGroup.getContext());
        racVar.setLayoutParams(new qg9(-1, -2));
        return new nf9(racVar);
    }
}
