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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v2e extends on9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ a3e e;

    public v2e(a3e a3eVar) {
        this.e = a3eVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        pn9 pn9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = pn9Var.canScrollVertically(-1);
        oae.b(new r82(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        pn9Var.B0(0);
    }

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TextPaint textPaint;
        TextPaint textPaint2;
        String str;
        TLRPC.Message message;
        int i2;
        TLRPC.Message message2;
        long j;
        CharSequence replace;
        CharSequence m;
        TLRPC.Chat O0;
        String str2;
        ArrayList arrayList = this.c;
        w2e w2eVar = (w2e) arrayList.get(i);
        z2e z2eVar = (z2e) qo9Var.a;
        boolean z = i < arrayList.size() - 1;
        z2eVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = w2eVar.a;
        z2eVar.c = z;
        a3e a3eVar = z2eVar.y;
        int i3 = a3eVar.a;
        TextPaint textPaint3 = a3eVar.r0;
        boolean z2 = a3eVar.c;
        boolean z3 = a3eVar.d;
        TextPaint textPaint4 = a3eVar.s0;
        long j2 = a3eVar.b;
        TextPaint textPaint5 = a3eVar.q0;
        bqd bqdVar = a3eVar.e;
        wp7 w1 = wp7.w1(i3);
        vg0 vg0Var = z2eVar.a;
        vg0Var.setAnimatedEmojiDrawable(null);
        vg0Var.c();
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        vg0Var.setRoundRadius(0);
        int u0 = fqd.u0(fqd.s6, bqdVar);
        vg0Var.setColorFilter(null);
        iaa iaaVar = w2eVar.b;
        if (iaaVar != null) {
            String f = a3eVar.f(iaaVar.a);
            hh7 hh7Var = iaaVar.d;
            TLRPC.Message message3 = hh7Var != null ? hh7Var.k : null;
            i2 = (int) iaaVar.f;
            z2eVar.n = false;
            z2eVar.r = iaaVar.b;
            je0 je0Var = new je0((bqd) null);
            vg0Var.setRoundRadius(an.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (iaaVar.a == aee.h(i3).e()) {
                je0Var.f(22);
                je0Var.p = 0.38f;
                vg0Var.setImageDrawable(je0Var);
            } else {
                long j3 = iaaVar.a;
                if (j3 == 2666000) {
                    je0Var.f(21);
                    je0Var.p = 0.38f;
                    vg0Var.setImageDrawable(je0Var);
                } else {
                    TLObject b2 = j3 > 0 ? w1.b2(Long.valueOf(j3)) : w1.O0(Long.valueOf(-j3));
                    je0Var.o(b2);
                    vg0Var.g(b2, je0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M0 = oo6.M0(2131743433, null);
                if (z3) {
                    je0 je0Var2 = new je0((bqd) null);
                    je0Var2.f(1);
                    je0Var2.p = 0.38f;
                    vg0Var.setRoundRadius(an.M(10.0f));
                    vg0Var.setImageDrawable(je0Var2);
                } else {
                    vg0Var.setImageResource(R.drawable.other_chats);
                    vg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) w1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((hh7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) w1.W.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                z2eVar.n = w1.t2(a3eVar.b, 0L, null);
                z2eVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                z2eVar.n = w1.t2(a3eVar.b, tL_forumTopic.id, null);
                z2eVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = cm3.n(tL_forumTopic.from_id);
                    TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                    je0 je0Var3 = new je0((bqd) null);
                    je0Var3.o(b22);
                    vg0Var.setRoundRadius(an.M(10.0f));
                    vg0Var.g(b22, je0Var3);
                    str = b22 instanceof TLRPC.User ? nee.r((TLRPC.User) b22) : b22 instanceof TLRPC.Chat ? ((TLRPC.Chat) b22).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        vg0Var.setImageResource(R.drawable.msg_filled_general);
                        vg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            vg0Var.setAnimatedEmojiDrawable(pn.m(aee.w0, j4, null, 3));
                        } else {
                            message = message4;
                            vg0Var.setImageDrawable(ix4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        z2eVar.s = w2eVar.a() == a3eVar.O;
        z2eVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = fqd.A6;
        textPaint5.setColor(fqd.u0(i6, bqdVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(fqd.q1(0.6f, fqd.u0(i6, bqdVar)));
        int M = a3eVar.M - an.M(40.0f);
        String e1 = message2 != null ? oo6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        z2eVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - an.M(26.0f)) - z2eVar.f.getWidth()) - an.M(6.0f)) - (z2eVar.n ? an.M(18.0f) : 0)) - (z2eVar.r ? an.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = a3eVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                hh7 hh7Var2 = new hh7(i3, message2, false, false);
                CharSequence charSequence2 = hh7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = hh7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !hh7Var2.k.out) {
                    long F1 = hh7.F1(message2.from_id);
                    if (F1 > 0) {
                        TLRPC.User b23 = wp7.w1(i3).b2(Long.valueOf(F1));
                        if (b23 != null) {
                            str2 = nee.k(b23, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (F1 < 0 && F1 != j && (O0 = wp7.w1(i3).O0(Long.valueOf(-F1))) != null) {
                            str2 = O0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = o24.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(a3eVar.P)) {
            if (a3eVar.m(w2eVar)) {
                CharSequence y1 = an.y1(replace2, a3eVar.P, bqdVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = a3eVar.e(w2eVar);
                String p = e instanceof TLRPC.User ? nee.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? xg2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(a3eVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = a3eVar.e(w2eVar);
                    sb.append(e2 instanceof TLRPC.User ? nee.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? xg2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder y12 = an.y1(sb.toString(), a3eVar.P, bqdVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = o24.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        z2eVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = z2eVar.h;
        int measureText = M - (str4 != null ? ((int) a3eVar.t0.measureText(str4)) + an.M(22.0f) : 0);
        z2eVar.e = yib.c(m, textPaint6, Math.max(1, measureText), alignment, an.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (z2eVar.n && z2eVar.w == null) {
            z2eVar.w = z2eVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (z2eVar.r && z2eVar.x == null) {
            z2eVar.x = z2eVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        z2eVar.requestLayout();
        z2eVar.invalidate();
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        z2e z2eVar = new z2e(this.e, viewGroup.getContext());
        z2eVar.setLayoutParams(new co9(-1, -2));
        return new zm9(z2eVar);
    }
}
