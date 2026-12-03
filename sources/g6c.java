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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g6c extends lc9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ l6c e;

    public g6c(l6c l6cVar) {
        this.e = l6cVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        mc9 mc9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = mc9Var.canScrollVertically(-1);
        b38.a(new u62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        mc9Var.z0(0);
    }

    @Override // sc9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        h6c h6cVar = (h6c) arrayList.get(i);
        k6c k6cVar = (k6c) pd9Var.a;
        boolean z = i < arrayList.size() - 1;
        k6cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = h6cVar.a;
        k6cVar.c = z;
        l6c l6cVar = k6cVar.y;
        int i3 = l6cVar.a;
        TextPaint textPaint3 = l6cVar.o0;
        boolean z2 = l6cVar.c;
        boolean z3 = l6cVar.d;
        TextPaint textPaint4 = l6cVar.p0;
        long j2 = l6cVar.b;
        TextPaint textPaint5 = l6cVar.n0;
        stb stbVar = l6cVar.e;
        zg7 s1 = zg7.s1(i3);
        af0 af0Var = k6cVar.a;
        af0Var.setAnimatedEmojiDrawable(null);
        af0Var.b();
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        af0Var.setRoundRadius(0);
        int v0 = xtb.v0(xtb.y6, stbVar);
        af0Var.setColorFilter(null);
        wy9 wy9Var = h6cVar.b;
        if (wy9Var != null) {
            String f = l6cVar.f(wy9Var.a);
            t87 t87Var = wy9Var.d;
            TLRPC.Message message3 = t87Var != null ? t87Var.k : null;
            i2 = (int) wy9Var.f;
            k6cVar.n = false;
            k6cVar.r = wy9Var.b;
            oc0 oc0Var = new oc0((stb) null);
            af0Var.setRoundRadius(ol.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (wy9Var.a == ygc.h(i3).e()) {
                oc0Var.f(22);
                oc0Var.p = 0.38f;
                af0Var.setImageDrawable(oc0Var);
            } else {
                long j3 = wy9Var.a;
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
                String M02 = pf6.M0(2131743625, null);
                if (z3) {
                    oc0 oc0Var2 = new oc0((stb) null);
                    oc0Var2.f(1);
                    oc0Var2.p = 0.38f;
                    af0Var.setRoundRadius(ol.M(10.0f));
                    af0Var.setImageDrawable(oc0Var2);
                } else {
                    af0Var.setImageResource(R.drawable.other_chats);
                    af0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((t87) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                k6cVar.n = s1.p2(l6cVar.b, 0L, null);
                k6cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                k6cVar.n = s1.p2(l6cVar.b, tL_forumTopic.id, null);
                k6cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = uh3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    oc0 oc0Var3 = new oc0((stb) null);
                    oc0Var3.o(X12);
                    af0Var.setRoundRadius(ol.M(10.0f));
                    af0Var.g(X12, oc0Var3);
                    str = X12 instanceof TLRPC.User ? mhc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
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
                            af0Var.setAnimatedEmojiDrawable(dm.m(ygc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            af0Var.setImageDrawable(kr4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        k6cVar.s = h6cVar.a() == l6cVar.L;
        k6cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = xtb.G6;
        textPaint5.setColor(xtb.v0(i6, stbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(xtb.p1(0.6f, xtb.v0(i6, stbVar)));
        int M = l6cVar.J - ol.M(40.0f);
        String e1 = message2 != null ? pf6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        k6cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - ol.M(26.0f)) - k6cVar.f.getWidth()) - ol.M(6.0f)) - (k6cVar.n ? ol.M(18.0f) : 0)) - (k6cVar.r ? ol.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = l6cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                t87 t87Var2 = new t87(i3, message2, false, false);
                CharSequence charSequence2 = t87Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = t87Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !t87Var2.k.out) {
                    long B1 = t87.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User X13 = zg7.s1(i3).X1(Long.valueOf(B1));
                        if (X13 != null) {
                            str2 = mhc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (B1 < 0 && B1 != j && (M0 = zg7.s1(i3).M0(Long.valueOf(-B1))) != null) {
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
        if (!TextUtils.isEmpty(l6cVar.M)) {
            if (l6cVar.m(h6cVar)) {
                CharSequence v1 = ol.v1(replace2, l6cVar.M, stbVar);
                if (v1 != null) {
                    replace2 = v1;
                }
            } else {
                TLObject e = l6cVar.e(h6cVar);
                String p = e instanceof TLRPC.User ? mhc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(l6cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = l6cVar.e(h6cVar);
                    sb.append(e2 instanceof TLRPC.User ? mhc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder v12 = ol.v1(sb.toString(), l6cVar.M, stbVar);
                    if (v12 != null) {
                        m = v12;
                    }
                }
            }
        }
        CharSequence m2 = sx3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        k6cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = k6cVar.h;
        int measureText = M - (str4 != null ? ((int) l6cVar.q0.measureText(str4)) + ol.M(22.0f) : 0);
        k6cVar.e = g6b.c(m, textPaint6, Math.max(1, measureText), alignment, ol.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (k6cVar.n && k6cVar.w == null) {
            k6cVar.w = k6cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (k6cVar.r && k6cVar.x == null) {
            k6cVar.x = k6cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        k6cVar.requestLayout();
        k6cVar.invalidate();
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        k6c k6cVar = new k6c(this.e, viewGroup.getContext());
        k6cVar.setLayoutParams(new bd9(-1, -2));
        return new wb9(k6cVar);
    }
}
