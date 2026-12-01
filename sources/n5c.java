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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class n5c extends tb9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ s5c e;

    public n5c(s5c s5cVar) {
        this.e = s5cVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ub9 ub9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ub9Var.canScrollVertically(-1);
        l28.a(new h62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        ub9Var.z0(0);
    }

    @Override // cc9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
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
        o5c o5cVar = (o5c) arrayList.get(i);
        r5c r5cVar = (r5c) zc9Var.a;
        boolean z = i < arrayList.size() - 1;
        r5cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = o5cVar.a;
        r5cVar.c = z;
        s5c s5cVar = r5cVar.y;
        int i3 = s5cVar.a;
        TextPaint textPaint3 = s5cVar.o0;
        boolean z2 = s5cVar.c;
        boolean z3 = s5cVar.d;
        TextPaint textPaint4 = s5cVar.p0;
        long j2 = s5cVar.b;
        TextPaint textPaint5 = s5cVar.n0;
        atb atbVar = s5cVar.e;
        fg7 s1 = fg7.s1(i3);
        ne0 ne0Var = r5cVar.a;
        ne0Var.setAnimatedEmojiDrawable(null);
        ne0Var.b();
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
        ne0Var.setRoundRadius(0);
        int v0 = etb.v0(etb.y6, atbVar);
        ne0Var.setColorFilter(null);
        gy9 gy9Var = o5cVar.b;
        if (gy9Var != null) {
            String f = s5cVar.f(gy9Var.a);
            z77 z77Var = gy9Var.d;
            TLRPC.Message message3 = z77Var != null ? z77Var.k : null;
            i2 = (int) gy9Var.f;
            r5cVar.n = false;
            r5cVar.r = gy9Var.b;
            bc0 bc0Var = new bc0((atb) null);
            ne0Var.setRoundRadius(gl.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (gy9Var.a == dgc.h(i3).e()) {
                bc0Var.f(22);
                bc0Var.p = 0.38f;
                ne0Var.setImageDrawable(bc0Var);
            } else {
                long j3 = gy9Var.a;
                if (j3 == 2666000) {
                    bc0Var.f(21);
                    bc0Var.p = 0.38f;
                    ne0Var.setImageDrawable(bc0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    bc0Var.o(X1);
                    ne0Var.g(X1, bc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = ue6.M0(2131743629, null);
                if (z3) {
                    bc0 bc0Var2 = new bc0((atb) null);
                    bc0Var2.f(1);
                    bc0Var2.p = 0.38f;
                    ne0Var.setRoundRadius(gl.M(10.0f));
                    ne0Var.setImageDrawable(bc0Var2);
                } else {
                    ne0Var.setImageResource(R.drawable.other_chats);
                    ne0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((z77) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                r5cVar.n = s1.p2(s5cVar.b, 0L, null);
                r5cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                r5cVar.n = s1.p2(s5cVar.b, tL_forumTopic.id, null);
                r5cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = bh3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    bc0 bc0Var3 = new bc0((atb) null);
                    bc0Var3.o(X12);
                    ne0Var.setRoundRadius(gl.M(10.0f));
                    ne0Var.g(X12, bc0Var3);
                    str = X12 instanceof TLRPC.User ? rgc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        ne0Var.setImageResource(R.drawable.msg_filled_general);
                        ne0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            ne0Var.setAnimatedEmojiDrawable(vl.m(dgc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            ne0Var.setImageDrawable(qq4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        r5cVar.s = o5cVar.a() == s5cVar.L;
        r5cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = etb.G6;
        textPaint5.setColor(etb.v0(i6, atbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(etb.p1(0.6f, etb.v0(i6, atbVar)));
        int M = s5cVar.J - gl.M(40.0f);
        String e1 = message2 != null ? ue6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        r5cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - gl.M(26.0f)) - r5cVar.f.getWidth()) - gl.M(6.0f)) - (r5cVar.n ? gl.M(18.0f) : 0)) - (r5cVar.r ? gl.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = s5cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                z77 z77Var2 = new z77(i3, message2, false, false);
                CharSequence charSequence2 = z77Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = z77Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !z77Var2.k.out) {
                    long B1 = z77.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User X13 = fg7.s1(i3).X1(Long.valueOf(B1));
                        if (X13 != null) {
                            str2 = rgc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (B1 < 0 && B1 != j && (M0 = fg7.s1(i3).M0(Long.valueOf(-B1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = yw3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(s5cVar.M)) {
            if (s5cVar.m(o5cVar)) {
                CharSequence v1 = gl.v1(replace2, s5cVar.M, atbVar);
                if (v1 != null) {
                    replace2 = v1;
                }
            } else {
                TLObject e = s5cVar.e(o5cVar);
                String p = e instanceof TLRPC.User ? rgc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ae2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(s5cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = s5cVar.e(o5cVar);
                    sb.append(e2 instanceof TLRPC.User ? rgc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ae2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder v12 = gl.v1(sb.toString(), s5cVar.M, atbVar);
                    if (v12 != null) {
                        m = v12;
                    }
                }
            }
        }
        CharSequence m2 = yw3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        r5cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = r5cVar.h;
        int measureText = M - (str4 != null ? ((int) s5cVar.q0.measureText(str4)) + gl.M(22.0f) : 0);
        r5cVar.e = n5b.c(m, textPaint6, Math.max(1, measureText), alignment, gl.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (r5cVar.n && r5cVar.w == null) {
            r5cVar.w = r5cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (r5cVar.r && r5cVar.x == null) {
            r5cVar.x = r5cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        r5cVar.requestLayout();
        r5cVar.invalidate();
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        r5c r5cVar = new r5c(this.e, viewGroup.getContext());
        r5cVar.setLayoutParams(new lc9(-1, -2));
        return new eb9(r5cVar);
    }
}
