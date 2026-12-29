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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mye extends bh9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ rye e;

    public mye(rye ryeVar) {
        this.e = ryeVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ch9 ch9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ch9Var.canScrollVertically(-1);
        p88.a(new t62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        ch9Var.B0(0);
    }

    @Override // gh9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        TextPaint textPaint;
        TextPaint textPaint2;
        String str;
        TLRPC.Message message;
        int i2;
        TLRPC.Message message2;
        long j;
        CharSequence replace;
        CharSequence m;
        bxb O0;
        String str2;
        ArrayList arrayList = this.c;
        nye nyeVar = (nye) arrayList.get(i);
        qye qyeVar = (qye) ci9Var.a;
        boolean z = i < arrayList.size() - 1;
        qyeVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = nyeVar.a;
        qyeVar.c = z;
        rye ryeVar = qyeVar.y;
        int i3 = ryeVar.a;
        TextPaint textPaint3 = ryeVar.r0;
        boolean z2 = ryeVar.c;
        boolean z3 = ryeVar.d;
        TextPaint textPaint4 = ryeVar.s0;
        long j2 = ryeVar.b;
        TextPaint textPaint5 = ryeVar.q0;
        ule uleVar = ryeVar.e;
        mk7 w1 = mk7.w1(i3);
        cg0 cg0Var = qyeVar.a;
        cg0Var.setAnimatedEmojiDrawable(null);
        cg0Var.c();
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        cg0Var.setRoundRadius(0);
        int u0 = yle.u0(yle.s6, uleVar);
        cg0Var.setColorFilter(null);
        m3a m3aVar = nyeVar.b;
        if (m3aVar != null) {
            String f = ryeVar.f(m3aVar.a);
            dc7 dc7Var = m3aVar.d;
            TLRPC.Message message3 = dc7Var != null ? dc7Var.k : null;
            i2 = (int) m3aVar.f;
            qyeVar.n = false;
            qyeVar.r = m3aVar.b;
            sd0 sd0Var = new sd0((ule) null);
            cg0Var.setRoundRadius(nm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (m3aVar.a == t9f.h(i3).e()) {
                sd0Var.f(22);
                sd0Var.p = 0.38f;
                cg0Var.setImageDrawable(sd0Var);
            } else {
                long j3 = m3aVar.a;
                if (j3 == 2666000) {
                    sd0Var.f(21);
                    sd0Var.p = 0.38f;
                    cg0Var.setImageDrawable(sd0Var);
                } else {
                    TLObject b2 = j3 > 0 ? w1.b2(Long.valueOf(j3)) : w1.O0(Long.valueOf(-j3));
                    sd0Var.q(b2);
                    cg0Var.g(b2, sd0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M0 = fj6.M0(2131743399, null);
                if (z3) {
                    sd0 sd0Var2 = new sd0((ule) null);
                    sd0Var2.f(1);
                    sd0Var2.p = 0.38f;
                    cg0Var.setRoundRadius(nm.M(10.0f));
                    cg0Var.setImageDrawable(sd0Var2);
                } else {
                    cg0Var.setImageResource(R.drawable.other_chats);
                    cg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) w1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((dc7) arrayList2.get(0)).k;
                g0c g0cVar = (g0c) w1.W.f(j2);
                int i4 = g0cVar != null ? g0cVar.unread_count : 0;
                qyeVar.n = w1.t2(ryeVar.b, 0L, null);
                qyeVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                qyeVar.n = w1.t2(ryeVar.b, tL_forumTopic.id, null);
                qyeVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = gj3.n(tL_forumTopic.from_id);
                    TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                    sd0 sd0Var3 = new sd0((ule) null);
                    sd0Var3.q(b22);
                    cg0Var.setRoundRadius(nm.M(10.0f));
                    cg0Var.g(b22, sd0Var3);
                    str = b22 instanceof k2d ? faf.r((k2d) b22) : b22 instanceof bxb ? ((bxb) b22).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        cg0Var.setImageResource(R.drawable.msg_filled_general);
                        cg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            cg0Var.setAnimatedEmojiDrawable(cn.m(t9f.w0, j4, null, 3));
                        } else {
                            message = message4;
                            cg0Var.setImageDrawable(lt4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        qyeVar.s = nyeVar.a() == ryeVar.O;
        qyeVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = yle.A6;
        textPaint5.setColor(yle.u0(i6, uleVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(yle.q1(0.6f, yle.u0(i6, uleVar)));
        int M = ryeVar.M - nm.M(40.0f);
        String e1 = message2 != null ? fj6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        qyeVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - nm.M(26.0f)) - qyeVar.f.getWidth()) - nm.M(6.0f)) - (qyeVar.n ? nm.M(18.0f) : 0)) - (qyeVar.r ? nm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = ryeVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                dc7 dc7Var2 = new dc7(i3, message2, false, false);
                CharSequence charSequence2 = dc7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = dc7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !dc7Var2.k.out) {
                    long G1 = dc7.G1(message2.from_id);
                    if (G1 > 0) {
                        k2d b23 = mk7.w1(i3).b2(Long.valueOf(G1));
                        if (b23 != null) {
                            str2 = faf.k(b23, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (G1 < 0 && G1 != j && (O0 = mk7.w1(i3).O0(Long.valueOf(-G1))) != null) {
                            str2 = O0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = oz3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(ryeVar.P)) {
            if (ryeVar.m(nyeVar)) {
                CharSequence y1 = nm.y1(replace2, ryeVar.P, uleVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = ryeVar.e(nyeVar);
                String p = e instanceof k2d ? faf.p((k2d) e) : e instanceof bxb ? qe2.K((bxb) e, false) : null;
                if (p != null && p.toLowerCase().contains(ryeVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = ryeVar.e(nyeVar);
                    sb.append(e2 instanceof k2d ? faf.p((k2d) e2) : e2 instanceof bxb ? qe2.K((bxb) e2, false) : null);
                    SpannableStringBuilder y12 = nm.y1(sb.toString(), ryeVar.P, uleVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = oz3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qyeVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = qyeVar.h;
        int measureText = M - (str4 != null ? ((int) ryeVar.t0.measureText(str4)) + nm.M(22.0f) : 0);
        qyeVar.e = mab.c(m, textPaint6, Math.max(1, measureText), alignment, nm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (qyeVar.n && qyeVar.w == null) {
            qyeVar.w = qyeVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (qyeVar.r && qyeVar.x == null) {
            qyeVar.x = qyeVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        qyeVar.requestLayout();
        qyeVar.invalidate();
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        qye qyeVar = new qye(this.e, viewGroup.getContext());
        qyeVar.setLayoutParams(new oh9(-1, -2));
        return new mg9(qyeVar);
    }
}
