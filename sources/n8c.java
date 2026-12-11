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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n8c extends xe9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ s8c e;

    public n8c(s8c s8cVar) {
        this.e = s8cVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ye9 ye9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ye9Var.canScrollVertically(-1);
        m58.a(new a72(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        ye9Var.z0(0);
    }

    @Override // df9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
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
        o8c o8cVar = (o8c) arrayList.get(i);
        r8c r8cVar = (r8c) zf9Var.a;
        boolean z = i < arrayList.size() - 1;
        r8cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = o8cVar.a;
        r8cVar.c = z;
        s8c s8cVar = r8cVar.y;
        int i3 = s8cVar.a;
        TextPaint textPaint3 = s8cVar.o0;
        boolean z2 = s8cVar.c;
        boolean z3 = s8cVar.d;
        TextPaint textPaint4 = s8cVar.p0;
        long j2 = s8cVar.b;
        TextPaint textPaint5 = s8cVar.n0;
        ewb ewbVar = s8cVar.e;
        li7 s1 = li7.s1(i3);
        lf0 lf0Var = r8cVar.a;
        lf0Var.setAnimatedEmojiDrawable(null);
        lf0Var.c();
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
        lf0Var.setRoundRadius(0);
        int w0 = jwb.w0(jwb.y6, ewbVar);
        lf0Var.setColorFilter(null);
        a1a a1aVar = o8cVar.b;
        if (a1aVar != null) {
            String f = s8cVar.f(a1aVar.a);
            ca7 ca7Var = a1aVar.d;
            TLRPC.Message message3 = ca7Var != null ? ca7Var.k : null;
            i2 = (int) a1aVar.f;
            r8cVar.n = false;
            r8cVar.r = a1aVar.b;
            zc0 zc0Var = new zc0((ewb) null);
            lf0Var.setRoundRadius(am.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (a1aVar.a == djc.h(i3).e()) {
                zc0Var.f(22);
                zc0Var.p = 0.38f;
                lf0Var.setImageDrawable(zc0Var);
            } else {
                long j3 = a1aVar.a;
                if (j3 == 2666000) {
                    zc0Var.f(21);
                    zc0Var.p = 0.38f;
                    lf0Var.setImageDrawable(zc0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    zc0Var.o(X1);
                    lf0Var.g(X1, zc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = jh6.M0(2131743558, null);
                if (z3) {
                    zc0 zc0Var2 = new zc0((ewb) null);
                    zc0Var2.f(1);
                    zc0Var2.p = 0.38f;
                    lf0Var.setRoundRadius(am.M(10.0f));
                    lf0Var.setImageDrawable(zc0Var2);
                } else {
                    lf0Var.setImageResource(R.drawable.other_chats);
                    lf0Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((ca7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                r8cVar.n = s1.p2(s8cVar.b, 0L, null);
                r8cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                r8cVar.n = s1.p2(s8cVar.b, tL_forumTopic.id, null);
                r8cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = fi3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    zc0 zc0Var3 = new zc0((ewb) null);
                    zc0Var3.o(X12);
                    lf0Var.setRoundRadius(am.M(10.0f));
                    lf0Var.g(X12, zc0Var3);
                    str = X12 instanceof TLRPC.User ? rjc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        lf0Var.setImageResource(R.drawable.msg_filled_general);
                        lf0Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            lf0Var.setAnimatedEmojiDrawable(pm.m(djc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            lf0Var.setImageDrawable(zr4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        r8cVar.s = o8cVar.a() == s8cVar.L;
        r8cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = jwb.G6;
        textPaint5.setColor(jwb.w0(i6, ewbVar));
        textPaint2.setColor(w0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(jwb.r1(0.6f, jwb.w0(i6, ewbVar)));
        int M = s8cVar.J - am.M(40.0f);
        String e1 = message2 != null ? jh6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        r8cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - am.M(26.0f)) - r8cVar.f.getWidth()) - am.M(6.0f)) - (r8cVar.n ? am.M(18.0f) : 0)) - (r8cVar.r ? am.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = s8cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                ca7 ca7Var2 = new ca7(i3, message2, false, false);
                CharSequence charSequence2 = ca7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = ca7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !ca7Var2.k.out) {
                    long C1 = ca7.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = li7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = rjc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = li7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = ay3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(s8cVar.M)) {
            if (s8cVar.m(o8cVar)) {
                CharSequence x1 = am.x1(replace2, s8cVar.M, ewbVar);
                if (x1 != null) {
                    replace2 = x1;
                }
            } else {
                TLObject e = s8cVar.e(o8cVar);
                String p = e instanceof TLRPC.User ? rjc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ve2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(s8cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = s8cVar.e(o8cVar);
                    sb.append(e2 instanceof TLRPC.User ? rjc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ve2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder x12 = am.x1(sb.toString(), s8cVar.M, ewbVar);
                    if (x12 != null) {
                        m = x12;
                    }
                }
            }
        }
        CharSequence m2 = ay3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        r8cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = r8cVar.h;
        int measureText = M - (str4 != null ? ((int) s8cVar.q0.measureText(str4)) + am.M(22.0f) : 0);
        r8cVar.e = u8b.c(m, textPaint6, Math.max(1, measureText), alignment, am.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (r8cVar.n && r8cVar.w == null) {
            r8cVar.w = r8cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (r8cVar.r && r8cVar.x == null) {
            r8cVar.x = r8cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        r8cVar.requestLayout();
        r8cVar.invalidate();
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        r8c r8cVar = new r8c(this.e, viewGroup.getContext());
        r8cVar.setLayoutParams(new lf9(-1, -2));
        return new ie9(r8cVar);
    }
}
