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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ajc extends an9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ fjc e;

    public ajc(fjc fjcVar) {
        this.e = fjcVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        bn9 bn9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = bn9Var.canScrollVertically(-1);
        h18.a(new c82(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        bn9Var.B0(0);
    }

    @Override // gn9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
        bjc bjcVar = (bjc) arrayList.get(i);
        ejc ejcVar = (ejc) co9Var.a;
        boolean z = i < arrayList.size() - 1;
        ejcVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = bjcVar.a;
        ejcVar.c = z;
        fjc fjcVar = ejcVar.y;
        int i3 = fjcVar.a;
        TextPaint textPaint3 = fjcVar.r0;
        boolean z2 = fjcVar.c;
        boolean z3 = fjcVar.d;
        TextPaint textPaint4 = fjcVar.s0;
        long j2 = fjcVar.b;
        TextPaint textPaint5 = fjcVar.q0;
        f6c f6cVar = fjcVar.e;
        ep7 s1 = ep7.s1(i3);
        xf0 xf0Var = ejcVar.a;
        xf0Var.setAnimatedEmojiDrawable(null);
        xf0Var.c();
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
        xf0Var.setRoundRadius(0);
        int u0 = j6c.u0(j6c.s6, f6cVar);
        xf0Var.setColorFilter(null);
        baa baaVar = bjcVar.b;
        if (baaVar != null) {
            String f = fjcVar.f(baaVar.a);
            ug7 ug7Var = baaVar.d;
            TLRPC.Message message3 = ug7Var != null ? ug7Var.k : null;
            i2 = (int) baaVar.f;
            ejcVar.n = false;
            ejcVar.r = baaVar.b;
            ld0 ld0Var = new ld0((f6c) null);
            xf0Var.setRoundRadius(cm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (baaVar.a == ztc.h(i3).e()) {
                ld0Var.f(22);
                ld0Var.p = 0.38f;
                xf0Var.setImageDrawable(ld0Var);
            } else {
                long j3 = baaVar.a;
                if (j3 == 2666000) {
                    ld0Var.f(21);
                    ld0Var.p = 0.38f;
                    xf0Var.setImageDrawable(ld0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    ld0Var.o(X1);
                    xf0Var.g(X1, ld0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = on6.M0(2131743506, null);
                if (z3) {
                    ld0 ld0Var2 = new ld0((f6c) null);
                    ld0Var2.f(1);
                    ld0Var2.p = 0.38f;
                    xf0Var.setRoundRadius(cm.M(10.0f));
                    xf0Var.setImageDrawable(ld0Var2);
                } else {
                    xf0Var.setImageResource(R.drawable.other_chats);
                    xf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((ug7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.W.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                ejcVar.n = s1.p2(fjcVar.b, 0L, null);
                ejcVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                ejcVar.n = s1.p2(fjcVar.b, tL_forumTopic.id, null);
                ejcVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = gl3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    ld0 ld0Var3 = new ld0((f6c) null);
                    ld0Var3.o(X12);
                    xf0Var.setRoundRadius(cm.M(10.0f));
                    xf0Var.g(X12, ld0Var3);
                    str = X12 instanceof TLRPC.User ? muc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        xf0Var.setImageResource(R.drawable.msg_filled_general);
                        xf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            xf0Var.setAnimatedEmojiDrawable(rm.m(ztc.w0, j4, null, 3));
                        } else {
                            message = message4;
                            xf0Var.setImageDrawable(lw4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        ejcVar.s = bjcVar.a() == fjcVar.O;
        ejcVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = j6c.A6;
        textPaint5.setColor(j6c.u0(i6, f6cVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(j6c.p1(0.6f, j6c.u0(i6, f6cVar)));
        int M = fjcVar.M - cm.M(40.0f);
        String e1 = message2 != null ? on6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        ejcVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - cm.M(26.0f)) - ejcVar.f.getWidth()) - cm.M(6.0f)) - (ejcVar.n ? cm.M(18.0f) : 0)) - (ejcVar.r ? cm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = fjcVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                ug7 ug7Var2 = new ug7(i3, message2, false, false);
                CharSequence charSequence2 = ug7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = ug7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !ug7Var2.k.out) {
                    long C1 = ug7.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = ep7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = muc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = ep7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = m14.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(fjcVar.P)) {
            if (fjcVar.m(bjcVar)) {
                CharSequence x1 = cm.x1(replace2, fjcVar.P, f6cVar);
                if (x1 != null) {
                    replace2 = x1;
                }
            } else {
                TLObject e = fjcVar.e(bjcVar);
                String p = e instanceof TLRPC.User ? muc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? dg2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(fjcVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = fjcVar.e(bjcVar);
                    sb.append(e2 instanceof TLRPC.User ? muc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? dg2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder x12 = cm.x1(sb.toString(), fjcVar.P, f6cVar);
                    if (x12 != null) {
                        m = x12;
                    }
                }
            }
        }
        CharSequence m2 = m14.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ejcVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = ejcVar.h;
        int measureText = M - (str4 != null ? ((int) fjcVar.t0.measureText(str4)) + cm.M(22.0f) : 0);
        ejcVar.e = gib.c(m, textPaint6, Math.max(1, measureText), alignment, cm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (ejcVar.n && ejcVar.w == null) {
            ejcVar.w = ejcVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (ejcVar.r && ejcVar.x == null) {
            ejcVar.x = ejcVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        ejcVar.requestLayout();
        ejcVar.invalidate();
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ejc ejcVar = new ejc(this.e, viewGroup.getContext());
        ejcVar.setLayoutParams(new on9(-1, -2));
        return new lm9(ejcVar);
    }
}
