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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class elc extends to9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ jlc e;

    public elc(jlc jlcVar) {
        this.e = jlcVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        uo9 uo9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = uo9Var.canScrollVertically(-1);
        v28.a(new z82(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        uo9Var.B0(0);
    }

    @Override // zo9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TextPaint textPaint;
        TextPaint textPaint2;
        String str;
        TLRPC.Message message;
        int i2;
        TLRPC.Message message2;
        long j;
        CharSequence replace;
        CharSequence m;
        TLRPC.Chat N0;
        String str2;
        ArrayList arrayList = this.c;
        flc flcVar = (flc) arrayList.get(i);
        ilc ilcVar = (ilc) vp9Var.a;
        boolean z = i < arrayList.size() - 1;
        ilcVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = flcVar.a;
        ilcVar.c = z;
        jlc jlcVar = ilcVar.y;
        int i3 = jlcVar.a;
        TextPaint textPaint3 = jlcVar.r0;
        boolean z2 = jlcVar.c;
        boolean z3 = jlcVar.d;
        TextPaint textPaint4 = jlcVar.s0;
        long j2 = jlcVar.b;
        TextPaint textPaint5 = jlcVar.q0;
        h8c h8cVar = jlcVar.e;
        pq7 v1 = pq7.v1(i3);
        yg0 yg0Var = ilcVar.a;
        yg0Var.setAnimatedEmojiDrawable(null);
        yg0Var.c();
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        yg0Var.setRoundRadius(0);
        int u0 = l8c.u0(l8c.s6, h8cVar);
        yg0Var.setColorFilter(null);
        pba pbaVar = flcVar.b;
        if (pbaVar != null) {
            String f = jlcVar.f(pbaVar.a);
            fi7 fi7Var = pbaVar.d;
            TLRPC.Message message3 = fi7Var != null ? fi7Var.k : null;
            i2 = (int) pbaVar.f;
            ilcVar.n = false;
            ilcVar.r = pbaVar.b;
            le0 le0Var = new le0((h8c) null);
            yg0Var.setRoundRadius(cn.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (pbaVar.a == hwc.h(i3).e()) {
                le0Var.f(22);
                le0Var.p = 0.38f;
                yg0Var.setImageDrawable(le0Var);
            } else {
                long j3 = pbaVar.a;
                if (j3 == 2666000) {
                    le0Var.f(21);
                    le0Var.p = 0.38f;
                    yg0Var.setImageDrawable(le0Var);
                } else {
                    TLObject a2 = j3 > 0 ? v1.a2(Long.valueOf(j3)) : v1.N0(Long.valueOf(-j3));
                    le0Var.o(a2);
                    yg0Var.g(a2, le0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M0 = xo6.M0(2131743430, null);
                if (z3) {
                    le0 le0Var2 = new le0((h8c) null);
                    le0Var2.f(1);
                    le0Var2.p = 0.38f;
                    yg0Var.setRoundRadius(cn.M(10.0f));
                    yg0Var.setImageDrawable(le0Var2);
                } else {
                    yg0Var.setImageResource(R.drawable.other_chats);
                    yg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) v1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((fi7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) v1.W.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                ilcVar.n = v1.s2(jlcVar.b, 0L, null);
                ilcVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                ilcVar.n = v1.s2(jlcVar.b, tL_forumTopic.id, null);
                ilcVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = km3.n(tL_forumTopic.from_id);
                    TLObject a22 = n > 0 ? v1.a2(Long.valueOf(n)) : v1.N0(Long.valueOf(-n));
                    le0 le0Var3 = new le0((h8c) null);
                    le0Var3.o(a22);
                    yg0Var.setRoundRadius(cn.M(10.0f));
                    yg0Var.g(a22, le0Var3);
                    str = a22 instanceof TLRPC.User ? uwc.r((TLRPC.User) a22) : a22 instanceof TLRPC.Chat ? ((TLRPC.Chat) a22).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        yg0Var.setImageResource(R.drawable.msg_filled_general);
                        yg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            yg0Var.setAnimatedEmojiDrawable(rn.m(hwc.w0, j4, null, 3));
                        } else {
                            message = message4;
                            yg0Var.setImageDrawable(px4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        ilcVar.s = flcVar.a() == jlcVar.O;
        ilcVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = l8c.A6;
        textPaint5.setColor(l8c.u0(i6, h8cVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(l8c.q1(0.6f, l8c.u0(i6, h8cVar)));
        int M = jlcVar.M - cn.M(40.0f);
        String e1 = message2 != null ? xo6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        ilcVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - cn.M(26.0f)) - ilcVar.f.getWidth()) - cn.M(6.0f)) - (ilcVar.n ? cn.M(18.0f) : 0)) - (ilcVar.r ? cn.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = jlcVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                fi7 fi7Var2 = new fi7(i3, message2, false, false);
                CharSequence charSequence2 = fi7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = fi7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !fi7Var2.k.out) {
                    long F1 = fi7.F1(message2.from_id);
                    if (F1 > 0) {
                        TLRPC.User a23 = pq7.v1(i3).a2(Long.valueOf(F1));
                        if (a23 != null) {
                            str2 = uwc.k(a23, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (F1 < 0 && F1 != j && (N0 = pq7.v1(i3).N0(Long.valueOf(-F1))) != null) {
                            str2 = N0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = u24.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(jlcVar.P)) {
            if (jlcVar.m(flcVar)) {
                CharSequence y1 = cn.y1(replace2, jlcVar.P, h8cVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = jlcVar.e(flcVar);
                String p = e instanceof TLRPC.User ? uwc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? hh2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(jlcVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = jlcVar.e(flcVar);
                    sb.append(e2 instanceof TLRPC.User ? uwc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? hh2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder y12 = cn.y1(sb.toString(), jlcVar.P, h8cVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = u24.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ilcVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = ilcVar.h;
        int measureText = M - (str4 != null ? ((int) jlcVar.t0.measureText(str4)) + cn.M(22.0f) : 0);
        ilcVar.e = ekb.c(m, textPaint6, Math.max(1, measureText), alignment, cn.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (ilcVar.n && ilcVar.w == null) {
            ilcVar.w = ilcVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (ilcVar.r && ilcVar.x == null) {
            ilcVar.x = ilcVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        ilcVar.requestLayout();
        ilcVar.invalidate();
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        ilc ilcVar = new ilc(this.e, viewGroup.getContext());
        ilcVar.setLayoutParams(new hp9(-1, -2));
        return new eo9(ilcVar);
    }
}
