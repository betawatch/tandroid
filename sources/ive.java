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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ive extends jf9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ nve e;

    public ive(nve nveVar) {
        this.e = nveVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        kf9 kf9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = kf9Var.canScrollVertically(-1);
        s2f.b(new s62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        kf9Var.B0(0);
    }

    @Override // of9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        TextPaint textPaint;
        TextPaint textPaint2;
        String str;
        TLRPC.Message message;
        int i2;
        TLRPC.Message message2;
        long j;
        CharSequence replace;
        CharSequence m;
        tub O0;
        String str2;
        ArrayList arrayList = this.c;
        jve jveVar = (jve) arrayList.get(i);
        mve mveVar = (mve) kg9Var.a;
        boolean z = i < arrayList.size() - 1;
        mveVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = jveVar.a;
        mveVar.c = z;
        nve nveVar = mveVar.y;
        int i3 = nveVar.a;
        TextPaint textPaint3 = nveVar.r0;
        boolean z2 = nveVar.c;
        boolean z3 = nveVar.d;
        TextPaint textPaint4 = nveVar.s0;
        long j2 = nveVar.b;
        TextPaint textPaint5 = nveVar.q0;
        wie wieVar = nveVar.e;
        gj7 w1 = gj7.w1(i3);
        cg0 cg0Var = mveVar.a;
        cg0Var.setAnimatedEmojiDrawable(null);
        cg0Var.c();
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        cg0Var.setRoundRadius(0);
        int u0 = aje.u0(aje.s6, wieVar);
        cg0Var.setColorFilter(null);
        r1a r1aVar = jveVar.b;
        if (r1aVar != null) {
            String f = nveVar.f(r1aVar.a);
            xa7 xa7Var = r1aVar.d;
            TLRPC.Message message3 = xa7Var != null ? xa7Var.k : null;
            i2 = (int) r1aVar.f;
            mveVar.n = false;
            mveVar.r = r1aVar.b;
            sd0 sd0Var = new sd0((wie) null);
            cg0Var.setRoundRadius(nm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (r1aVar.a == b6f.h(i3).e()) {
                sd0Var.f(22);
                sd0Var.p = 0.38f;
                cg0Var.setImageDrawable(sd0Var);
            } else {
                long j3 = r1aVar.a;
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
                String M0 = ki6.M0(2131743433, null);
                if (z3) {
                    sd0 sd0Var2 = new sd0((wie) null);
                    sd0Var2.f(1);
                    sd0Var2.p = 0.38f;
                    cg0Var.setRoundRadius(nm.M(10.0f));
                    cg0Var.setImageDrawable(sd0Var2);
                } else {
                    cg0Var.setImageResource(R.drawable.other_chats);
                    cg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) w1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((xa7) arrayList2.get(0)).k;
                yxb yxbVar = (yxb) w1.W.f(j2);
                int i4 = yxbVar != null ? yxbVar.unread_count : 0;
                mveVar.n = w1.t2(nveVar.b, 0L, null);
                mveVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                mveVar.n = w1.t2(nveVar.b, tL_forumTopic.id, null);
                mveVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = fj3.n(tL_forumTopic.from_id);
                    TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                    sd0 sd0Var3 = new sd0((wie) null);
                    sd0Var3.q(b22);
                    cg0Var.setRoundRadius(nm.M(10.0f));
                    cg0Var.g(b22, sd0Var3);
                    str = b22 instanceof qzc ? n6f.r((qzc) b22) : b22 instanceof tub ? ((tub) b22).title : str;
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
                            cg0Var.setAnimatedEmojiDrawable(cn.m(b6f.w0, j4, null, 3));
                        } else {
                            message = message4;
                            cg0Var.setImageDrawable(kt4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        mveVar.s = jveVar.a() == nveVar.O;
        mveVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = aje.A6;
        textPaint5.setColor(aje.u0(i6, wieVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(aje.q1(0.6f, aje.u0(i6, wieVar)));
        int M = nveVar.M - nm.M(40.0f);
        String e1 = message2 != null ? ki6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        mveVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - nm.M(26.0f)) - mveVar.f.getWidth()) - nm.M(6.0f)) - (mveVar.n ? nm.M(18.0f) : 0)) - (mveVar.r ? nm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = nveVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                xa7 xa7Var2 = new xa7(i3, message2, false, false);
                CharSequence charSequence2 = xa7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = xa7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !xa7Var2.k.out) {
                    long G1 = xa7.G1(message2.from_id);
                    if (G1 > 0) {
                        qzc b23 = gj7.w1(i3).b2(Long.valueOf(G1));
                        if (b23 != null) {
                            str2 = n6f.k(b23, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (G1 < 0 && G1 != j && (O0 = gj7.w1(i3).O0(Long.valueOf(-G1))) != null) {
                            str2 = O0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = nz3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(nveVar.P)) {
            if (nveVar.m(jveVar)) {
                CharSequence y1 = nm.y1(replace2, nveVar.P, wieVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = nveVar.e(jveVar);
                String p = e instanceof qzc ? n6f.p((qzc) e) : e instanceof tub ? pe2.K((tub) e, false) : null;
                if (p != null && p.toLowerCase().contains(nveVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = nveVar.e(jveVar);
                    sb.append(e2 instanceof qzc ? n6f.p((qzc) e2) : e2 instanceof tub ? pe2.K((tub) e2, false) : null);
                    SpannableStringBuilder y12 = nm.y1(sb.toString(), nveVar.P, wieVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = nz3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        mveVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = mveVar.h;
        int measureText = M - (str4 != null ? ((int) nveVar.t0.measureText(str4)) + nm.M(22.0f) : 0);
        mveVar.e = t8b.c(m, textPaint6, Math.max(1, measureText), alignment, nm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (mveVar.n && mveVar.w == null) {
            mveVar.w = mveVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (mveVar.r && mveVar.x == null) {
            mveVar.x = mveVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        mveVar.requestLayout();
        mveVar.invalidate();
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        mve mveVar = new mve(this.e, viewGroup.getContext());
        mveVar.setLayoutParams(new wf9(-1, -2));
        return new ue9(mveVar);
    }
}
