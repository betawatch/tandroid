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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u7c extends sd9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ z7c e;

    public u7c(z7c z7cVar) {
        this.e = z7cVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        td9 td9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = td9Var.canScrollVertically(-1);
        j48.a(new u62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        td9Var.z0(0);
    }

    @Override // yd9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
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
        v7c v7cVar = (v7c) arrayList.get(i);
        y7c y7cVar = (y7c) ue9Var.a;
        boolean z = i < arrayList.size() - 1;
        y7cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = v7cVar.a;
        y7cVar.c = z;
        z7c z7cVar = y7cVar.y;
        int i3 = z7cVar.a;
        TextPaint textPaint3 = z7cVar.o0;
        boolean z2 = z7cVar.c;
        boolean z3 = z7cVar.d;
        TextPaint textPaint4 = z7cVar.p0;
        long j2 = z7cVar.b;
        TextPaint textPaint5 = z7cVar.n0;
        hvb hvbVar = z7cVar.e;
        kh7 s1 = kh7.s1(i3);
        bf0 bf0Var = y7cVar.a;
        bf0Var.setAnimatedEmojiDrawable(null);
        bf0Var.b();
        bf0Var.setScaleX(1.0f);
        bf0Var.setScaleY(1.0f);
        bf0Var.setRoundRadius(0);
        int v0 = lvb.v0(lvb.y6, hvbVar);
        bf0Var.setColorFilter(null);
        d0a d0aVar = v7cVar.b;
        if (d0aVar != null) {
            String f = z7cVar.f(d0aVar.a);
            e97 e97Var = d0aVar.d;
            TLRPC.Message message3 = e97Var != null ? e97Var.k : null;
            i2 = (int) d0aVar.f;
            y7cVar.n = false;
            y7cVar.r = d0aVar.b;
            pc0 pc0Var = new pc0((hvb) null);
            bf0Var.setRoundRadius(pl.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (d0aVar.a == nic.h(i3).e()) {
                pc0Var.f(22);
                pc0Var.p = 0.38f;
                bf0Var.setImageDrawable(pc0Var);
            } else {
                long j3 = d0aVar.a;
                if (j3 == 2666000) {
                    pc0Var.f(21);
                    pc0Var.p = 0.38f;
                    bf0Var.setImageDrawable(pc0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    pc0Var.o(X1);
                    bf0Var.g(X1, pc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = ag6.M0(2131743580, null);
                if (z3) {
                    pc0 pc0Var2 = new pc0((hvb) null);
                    pc0Var2.f(1);
                    pc0Var2.p = 0.38f;
                    bf0Var.setRoundRadius(pl.M(10.0f));
                    bf0Var.setImageDrawable(pc0Var2);
                } else {
                    bf0Var.setImageResource(R.drawable.other_chats);
                    bf0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((e97) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                y7cVar.n = s1.p2(z7cVar.b, 0L, null);
                y7cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                y7cVar.n = s1.p2(z7cVar.b, tL_forumTopic.id, null);
                y7cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = uh3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    pc0 pc0Var3 = new pc0((hvb) null);
                    pc0Var3.o(X12);
                    bf0Var.setRoundRadius(pl.M(10.0f));
                    bf0Var.g(X12, pc0Var3);
                    str = X12 instanceof TLRPC.User ? bjc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        bf0Var.setImageResource(R.drawable.msg_filled_general);
                        bf0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            bf0Var.setAnimatedEmojiDrawable(em.m(nic.t0, j4, null, 3));
                        } else {
                            message = message4;
                            bf0Var.setImageDrawable(tr4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        y7cVar.s = v7cVar.a() == z7cVar.L;
        y7cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = lvb.G6;
        textPaint5.setColor(lvb.v0(i6, hvbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(lvb.p1(0.6f, lvb.v0(i6, hvbVar)));
        int M = z7cVar.J - pl.M(40.0f);
        String e1 = message2 != null ? ag6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        y7cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - pl.M(26.0f)) - y7cVar.f.getWidth()) - pl.M(6.0f)) - (y7cVar.n ? pl.M(18.0f) : 0)) - (y7cVar.r ? pl.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = z7cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                e97 e97Var2 = new e97(i3, message2, false, false);
                CharSequence charSequence2 = e97Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = e97Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !e97Var2.k.out) {
                    long C1 = e97.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = kh7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = bjc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = kh7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = ux3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(z7cVar.M)) {
            if (z7cVar.m(v7cVar)) {
                CharSequence w1 = pl.w1(replace2, z7cVar.M, hvbVar);
                if (w1 != null) {
                    replace2 = w1;
                }
            } else {
                TLObject e = z7cVar.e(v7cVar);
                String p = e instanceof TLRPC.User ? bjc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(z7cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = z7cVar.e(v7cVar);
                    sb.append(e2 instanceof TLRPC.User ? bjc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder w12 = pl.w1(sb.toString(), z7cVar.M, hvbVar);
                    if (w12 != null) {
                        m = w12;
                    }
                }
            }
        }
        CharSequence m2 = ux3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        y7cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = y7cVar.h;
        int measureText = M - (str4 != null ? ((int) z7cVar.q0.measureText(str4)) + pl.M(22.0f) : 0);
        y7cVar.e = u7b.c(m, textPaint6, Math.max(1, measureText), alignment, pl.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (y7cVar.n && y7cVar.w == null) {
            y7cVar.w = y7cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (y7cVar.r && y7cVar.x == null) {
            y7cVar.x = y7cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        y7cVar.requestLayout();
        y7cVar.invalidate();
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        y7c y7cVar = new y7c(this.e, viewGroup.getContext());
        y7cVar.setLayoutParams(new ge9(-1, -2));
        return new dd9(y7cVar);
    }
}
