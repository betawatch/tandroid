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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f6c extends kc9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ k6c e;

    public f6c(k6c k6cVar) {
        this.e = k6cVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        lc9 lc9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = lc9Var.canScrollVertically(-1);
        a38.a(new u62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        lc9Var.z0(0);
    }

    @Override // rc9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
        g6c g6cVar = (g6c) arrayList.get(i);
        j6c j6cVar = (j6c) od9Var.a;
        boolean z = i < arrayList.size() - 1;
        j6cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = g6cVar.a;
        j6cVar.c = z;
        k6c k6cVar = j6cVar.y;
        int i3 = k6cVar.a;
        TextPaint textPaint3 = k6cVar.o0;
        boolean z2 = k6cVar.c;
        boolean z3 = k6cVar.d;
        TextPaint textPaint4 = k6cVar.p0;
        long j2 = k6cVar.b;
        TextPaint textPaint5 = k6cVar.n0;
        rtb rtbVar = k6cVar.e;
        yg7 s1 = yg7.s1(i3);
        af0 af0Var = j6cVar.a;
        af0Var.setAnimatedEmojiDrawable(null);
        af0Var.b();
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        af0Var.setRoundRadius(0);
        int v0 = wtb.v0(wtb.y6, rtbVar);
        af0Var.setColorFilter(null);
        vy9 vy9Var = g6cVar.b;
        if (vy9Var != null) {
            String f = k6cVar.f(vy9Var.a);
            s87 s87Var = vy9Var.d;
            TLRPC.Message message3 = s87Var != null ? s87Var.k : null;
            i2 = (int) vy9Var.f;
            j6cVar.n = false;
            j6cVar.r = vy9Var.b;
            oc0 oc0Var = new oc0((rtb) null);
            af0Var.setRoundRadius(ol.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (vy9Var.a == xgc.h(i3).e()) {
                oc0Var.f(22);
                oc0Var.p = 0.38f;
                af0Var.setImageDrawable(oc0Var);
            } else {
                long j3 = vy9Var.a;
                if (j3 == 2666000) {
                    oc0Var.f(21);
                    oc0Var.p = 0.38f;
                    af0Var.setImageDrawable(oc0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    oc0Var.o(X1);
                    af0Var.g(X1, oc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = of6.M0(2131743625, null);
                if (z3) {
                    oc0 oc0Var2 = new oc0((rtb) null);
                    oc0Var2.f(1);
                    oc0Var2.p = 0.38f;
                    af0Var.setRoundRadius(ol.M(10.0f));
                    af0Var.setImageDrawable(oc0Var2);
                } else {
                    af0Var.setImageResource(R.drawable.other_chats);
                    af0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((s87) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                j6cVar.n = s1.p2(k6cVar.b, 0L, null);
                j6cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                j6cVar.n = s1.p2(k6cVar.b, tL_forumTopic.id, null);
                j6cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = uh3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    oc0 oc0Var3 = new oc0((rtb) null);
                    oc0Var3.o(X12);
                    af0Var.setRoundRadius(ol.M(10.0f));
                    af0Var.g(X12, oc0Var3);
                    str = X12 instanceof TLRPC.User ? lhc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        af0Var.setImageResource(R.drawable.msg_filled_general);
                        af0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            af0Var.setAnimatedEmojiDrawable(dm.m(xgc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            af0Var.setImageDrawable(jr4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        j6cVar.s = g6cVar.a() == k6cVar.L;
        j6cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = wtb.G6;
        textPaint5.setColor(wtb.v0(i6, rtbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(wtb.p1(0.6f, wtb.v0(i6, rtbVar)));
        int M = k6cVar.J - ol.M(40.0f);
        String e1 = message2 != null ? of6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        j6cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - ol.M(26.0f)) - j6cVar.f.getWidth()) - ol.M(6.0f)) - (j6cVar.n ? ol.M(18.0f) : 0)) - (j6cVar.r ? ol.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = k6cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                s87 s87Var2 = new s87(i3, message2, false, false);
                CharSequence charSequence2 = s87Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = s87Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !s87Var2.k.out) {
                    long B1 = s87.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User X13 = yg7.s1(i3).X1(Long.valueOf(B1));
                        if (X13 != null) {
                            str2 = lhc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (B1 < 0 && B1 != j && (M0 = yg7.s1(i3).M0(Long.valueOf(-B1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = sx3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(k6cVar.M)) {
            if (k6cVar.m(g6cVar)) {
                CharSequence v1 = ol.v1(replace2, k6cVar.M, rtbVar);
                if (v1 != null) {
                    replace2 = v1;
                }
            } else {
                TLObject e = k6cVar.e(g6cVar);
                String p = e instanceof TLRPC.User ? lhc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(k6cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = k6cVar.e(g6cVar);
                    sb.append(e2 instanceof TLRPC.User ? lhc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder v12 = ol.v1(sb.toString(), k6cVar.M, rtbVar);
                    if (v12 != null) {
                        m = v12;
                    }
                }
            }
        }
        CharSequence m2 = sx3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        j6cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = j6cVar.h;
        int measureText = M - (str4 != null ? ((int) k6cVar.q0.measureText(str4)) + ol.M(22.0f) : 0);
        j6cVar.e = f6b.c(m, textPaint6, Math.max(1, measureText), alignment, ol.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (j6cVar.n && j6cVar.w == null) {
            j6cVar.w = j6cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (j6cVar.r && j6cVar.x == null) {
            j6cVar.x = j6cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        j6cVar.requestLayout();
        j6cVar.invalidate();
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        j6c j6cVar = new j6c(this.e, viewGroup.getContext());
        j6cVar.setLayoutParams(new ad9(-1, -2));
        return new vb9(j6cVar);
    }
}
