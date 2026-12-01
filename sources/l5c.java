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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l5c extends sb9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ q5c e;

    public l5c(q5c q5cVar) {
        this.e = q5cVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        tb9 tb9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = tb9Var.canScrollVertically(-1);
        k28.a(new h62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        tb9Var.z0(0);
    }

    @Override // bc9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
        m5c m5cVar = (m5c) arrayList.get(i);
        p5c p5cVar = (p5c) yc9Var.a;
        boolean z = i < arrayList.size() - 1;
        p5cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = m5cVar.a;
        p5cVar.c = z;
        q5c q5cVar = p5cVar.y;
        int i3 = q5cVar.a;
        TextPaint textPaint3 = q5cVar.o0;
        boolean z2 = q5cVar.c;
        boolean z3 = q5cVar.d;
        TextPaint textPaint4 = q5cVar.p0;
        long j2 = q5cVar.b;
        TextPaint textPaint5 = q5cVar.n0;
        ysb ysbVar = q5cVar.e;
        fg7 s1 = fg7.s1(i3);
        ne0 ne0Var = p5cVar.a;
        ne0Var.setAnimatedEmojiDrawable(null);
        ne0Var.b();
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
        ne0Var.setRoundRadius(0);
        int v0 = ctb.v0(ctb.y6, ysbVar);
        ne0Var.setColorFilter(null);
        fy9 fy9Var = m5cVar.b;
        if (fy9Var != null) {
            String f = q5cVar.f(fy9Var.a);
            a87 a87Var = fy9Var.d;
            TLRPC.Message message3 = a87Var != null ? a87Var.k : null;
            i2 = (int) fy9Var.f;
            p5cVar.n = false;
            p5cVar.r = fy9Var.b;
            bc0 bc0Var = new bc0((ysb) null);
            ne0Var.setRoundRadius(gl.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (fy9Var.a == bgc.h(i3).e()) {
                bc0Var.f(22);
                bc0Var.p = 0.38f;
                ne0Var.setImageDrawable(bc0Var);
            } else {
                long j3 = fy9Var.a;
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
                String M02 = ve6.M0(2131743631, null);
                if (z3) {
                    bc0 bc0Var2 = new bc0((ysb) null);
                    bc0Var2.f(1);
                    bc0Var2.p = 0.38f;
                    ne0Var.setRoundRadius(gl.M(10.0f));
                    ne0Var.setImageDrawable(bc0Var2);
                } else {
                    ne0Var.setImageResource(R.drawable.other_chats);
                    ne0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((a87) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                p5cVar.n = s1.p2(q5cVar.b, 0L, null);
                p5cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                p5cVar.n = s1.p2(q5cVar.b, tL_forumTopic.id, null);
                p5cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = bh3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    bc0 bc0Var3 = new bc0((ysb) null);
                    bc0Var3.o(X12);
                    ne0Var.setRoundRadius(gl.M(10.0f));
                    ne0Var.g(X12, bc0Var3);
                    str = X12 instanceof TLRPC.User ? ogc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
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
                            ne0Var.setAnimatedEmojiDrawable(vl.m(bgc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            ne0Var.setImageDrawable(rq4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        p5cVar.s = m5cVar.a() == q5cVar.L;
        p5cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = ctb.G6;
        textPaint5.setColor(ctb.v0(i6, ysbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(ctb.p1(0.6f, ctb.v0(i6, ysbVar)));
        int M = q5cVar.J - gl.M(40.0f);
        String e1 = message2 != null ? ve6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        p5cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - gl.M(26.0f)) - p5cVar.f.getWidth()) - gl.M(6.0f)) - (p5cVar.n ? gl.M(18.0f) : 0)) - (p5cVar.r ? gl.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = q5cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                a87 a87Var2 = new a87(i3, message2, false, false);
                CharSequence charSequence2 = a87Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = a87Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !a87Var2.k.out) {
                    long B1 = a87.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User X13 = fg7.s1(i3).X1(Long.valueOf(B1));
                        if (X13 != null) {
                            str2 = ogc.k(X13, true);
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
                m = zw3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(q5cVar.M)) {
            if (q5cVar.m(m5cVar)) {
                CharSequence v1 = gl.v1(replace2, q5cVar.M, ysbVar);
                if (v1 != null) {
                    replace2 = v1;
                }
            } else {
                TLObject e = q5cVar.e(m5cVar);
                String p = e instanceof TLRPC.User ? ogc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ae2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(q5cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = q5cVar.e(m5cVar);
                    sb.append(e2 instanceof TLRPC.User ? ogc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ae2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder v12 = gl.v1(sb.toString(), q5cVar.M, ysbVar);
                    if (v12 != null) {
                        m = v12;
                    }
                }
            }
        }
        CharSequence m2 = zw3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        p5cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = p5cVar.h;
        int measureText = M - (str4 != null ? ((int) q5cVar.q0.measureText(str4)) + gl.M(22.0f) : 0);
        p5cVar.e = m5b.c(m, textPaint6, Math.max(1, measureText), alignment, gl.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (p5cVar.n && p5cVar.w == null) {
            p5cVar.w = p5cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (p5cVar.r && p5cVar.x == null) {
            p5cVar.x = p5cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        p5cVar.requestLayout();
        p5cVar.invalidate();
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        p5c p5cVar = new p5c(this.e, viewGroup.getContext());
        p5cVar.setLayoutParams(new kc9(-1, -2));
        return new db9(p5cVar);
    }
}
