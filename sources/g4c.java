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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g4c extends qa9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ l4c e;

    public g4c(l4c l4cVar) {
        this.e = l4cVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ra9 ra9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ra9Var.canScrollVertically(-1);
        g18.a(new p52(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        ra9Var.y0(0);
    }

    @Override // xa9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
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
        h4c h4cVar = (h4c) arrayList.get(i);
        k4c k4cVar = (k4c) ub9Var.a;
        boolean z = i < arrayList.size() - 1;
        k4cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = h4cVar.a;
        k4cVar.c = z;
        l4c l4cVar = k4cVar.y;
        int i3 = l4cVar.a;
        TextPaint textPaint3 = l4cVar.o0;
        boolean z2 = l4cVar.c;
        boolean z3 = l4cVar.d;
        TextPaint textPaint4 = l4cVar.p0;
        long j2 = l4cVar.b;
        TextPaint textPaint5 = l4cVar.n0;
        trb trbVar = l4cVar.e;
        ef7 s1 = ef7.s1(i3);
        de0 de0Var = k4cVar.a;
        de0Var.setAnimatedEmojiDrawable(null);
        de0Var.b();
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        de0Var.setRoundRadius(0);
        int v0 = xrb.v0(xrb.y6, trbVar);
        de0Var.setColorFilter(null);
        dx9 dx9Var = h4cVar.b;
        if (dx9Var != null) {
            String f = l4cVar.f(dx9Var.a);
            a77 a77Var = dx9Var.d;
            TLRPC.Message message3 = a77Var != null ? a77Var.k : null;
            i2 = (int) dx9Var.f;
            k4cVar.n = false;
            k4cVar.r = dx9Var.b;
            rb0 rb0Var = new rb0((trb) null);
            de0Var.setRoundRadius(hl.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (dx9Var.a == wec.h(i3).e()) {
                rb0Var.f(22);
                rb0Var.p = 0.38f;
                de0Var.setImageDrawable(rb0Var);
            } else {
                long j3 = dx9Var.a;
                if (j3 == 2666000) {
                    rb0Var.f(21);
                    rb0Var.p = 0.38f;
                    de0Var.setImageDrawable(rb0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    rb0Var.o(X1);
                    de0Var.g(X1, rb0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = xd6.M0(2131743631, null);
                if (z3) {
                    rb0 rb0Var2 = new rb0((trb) null);
                    rb0Var2.f(1);
                    rb0Var2.p = 0.38f;
                    de0Var.setRoundRadius(hl.M(10.0f));
                    de0Var.setImageDrawable(rb0Var2);
                } else {
                    de0Var.setImageResource(R.drawable.other_chats);
                    de0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((a77) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                k4cVar.n = s1.p2(l4cVar.b, 0L, null);
                k4cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                k4cVar.n = s1.p2(l4cVar.b, tL_forumTopic.id, null);
                k4cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = ig3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    rb0 rb0Var3 = new rb0((trb) null);
                    rb0Var3.o(X12);
                    de0Var.setRoundRadius(hl.M(10.0f));
                    de0Var.g(X12, rb0Var3);
                    str = X12 instanceof TLRPC.User ? jfc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        de0Var.setImageResource(R.drawable.msg_filled_general);
                        de0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            de0Var.setAnimatedEmojiDrawable(wl.m(wec.t0, j4, null, 3));
                        } else {
                            message = message4;
                            de0Var.setImageDrawable(up4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        k4cVar.s = h4cVar.a() == l4cVar.L;
        k4cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = xrb.G6;
        textPaint5.setColor(xrb.v0(i6, trbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(xrb.p1(0.6f, xrb.v0(i6, trbVar)));
        int M = l4cVar.J - hl.M(40.0f);
        String e1 = message2 != null ? xd6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        k4cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - hl.M(26.0f)) - k4cVar.f.getWidth()) - hl.M(6.0f)) - (k4cVar.n ? hl.M(18.0f) : 0)) - (k4cVar.r ? hl.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = l4cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                a77 a77Var2 = new a77(i3, message2, false, false);
                CharSequence charSequence2 = a77Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = a77Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !a77Var2.k.out) {
                    long B1 = a77.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User X13 = ef7.s1(i3).X1(Long.valueOf(B1));
                        if (X13 != null) {
                            str2 = jfc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (B1 < 0 && B1 != j && (M0 = ef7.s1(i3).M0(Long.valueOf(-B1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = bw3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(l4cVar.M)) {
            if (l4cVar.m(h4cVar)) {
                CharSequence v1 = hl.v1(replace2, l4cVar.M, trbVar);
                if (v1 != null) {
                    replace2 = v1;
                }
            } else {
                TLObject e = l4cVar.e(h4cVar);
                String p = e instanceof TLRPC.User ? jfc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? gd2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(l4cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = l4cVar.e(h4cVar);
                    sb.append(e2 instanceof TLRPC.User ? jfc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? gd2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder v12 = hl.v1(sb.toString(), l4cVar.M, trbVar);
                    if (v12 != null) {
                        m = v12;
                    }
                }
            }
        }
        CharSequence m2 = bw3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        k4cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = k4cVar.h;
        int measureText = M - (str4 != null ? ((int) l4cVar.q0.measureText(str4)) + hl.M(22.0f) : 0);
        k4cVar.e = i4b.c(m, textPaint6, Math.max(1, measureText), alignment, hl.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (k4cVar.n && k4cVar.w == null) {
            k4cVar.w = k4cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (k4cVar.r && k4cVar.x == null) {
            k4cVar.x = k4cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        k4cVar.requestLayout();
        k4cVar.invalidate();
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        k4c k4cVar = new k4c(this.e, viewGroup.getContext());
        k4cVar.setLayoutParams(new gb9(-1, -2));
        return new ba9(k4cVar);
    }
}
