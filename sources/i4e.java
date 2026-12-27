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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i4e extends no9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ n4e e;

    public i4e(n4e n4eVar) {
        this.e = n4eVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        oo9 oo9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = oo9Var.canScrollVertically(-1);
        re8.a(new s82(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        oo9Var.B0(0);
    }

    @Override // to9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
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
        j4e j4eVar = (j4e) arrayList.get(i);
        m4e m4eVar = (m4e) pp9Var.a;
        boolean z = i < arrayList.size() - 1;
        m4eVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = j4eVar.a;
        m4eVar.c = z;
        n4e n4eVar = m4eVar.y;
        int i3 = n4eVar.a;
        TextPaint textPaint3 = n4eVar.r0;
        boolean z2 = n4eVar.c;
        boolean z3 = n4eVar.d;
        TextPaint textPaint4 = n4eVar.s0;
        long j2 = n4eVar.b;
        TextPaint textPaint5 = n4eVar.q0;
        krd krdVar = n4eVar.e;
        kq7 w1 = kq7.w1(i3);
        vg0 vg0Var = m4eVar.a;
        vg0Var.setAnimatedEmojiDrawable(null);
        vg0Var.c();
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        vg0Var.setRoundRadius(0);
        int u0 = ord.u0(ord.s6, krdVar);
        vg0Var.setColorFilter(null);
        hba hbaVar = j4eVar.b;
        if (hbaVar != null) {
            String f = n4eVar.f(hbaVar.a);
            vh7 vh7Var = hbaVar.d;
            TLRPC.Message message3 = vh7Var != null ? vh7Var.k : null;
            i2 = (int) hbaVar.f;
            m4eVar.n = false;
            m4eVar.r = hbaVar.b;
            je0 je0Var = new je0((krd) null);
            vg0Var.setRoundRadius(an.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (hbaVar.a == mfe.h(i3).e()) {
                je0Var.f(22);
                je0Var.p = 0.38f;
                vg0Var.setImageDrawable(je0Var);
            } else {
                long j3 = hbaVar.a;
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
                String M0 = qo6.M0(2131743433, null);
                if (z3) {
                    je0 je0Var2 = new je0((krd) null);
                    je0Var2.f(1);
                    je0Var2.p = 0.38f;
                    vg0Var.setRoundRadius(an.M(10.0f));
                    vg0Var.setImageDrawable(je0Var2);
                } else {
                    vg0Var.setImageResource(R.drawable.other_chats);
                    vg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) w1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((vh7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) w1.W.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                m4eVar.n = w1.t2(n4eVar.b, 0L, null);
                m4eVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                m4eVar.n = w1.t2(n4eVar.b, tL_forumTopic.id, null);
                m4eVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = dm3.n(tL_forumTopic.from_id);
                    TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                    je0 je0Var3 = new je0((krd) null);
                    je0Var3.o(b22);
                    vg0Var.setRoundRadius(an.M(10.0f));
                    vg0Var.g(b22, je0Var3);
                    str = b22 instanceof TLRPC.User ? zfe.r((TLRPC.User) b22) : b22 instanceof TLRPC.Chat ? ((TLRPC.Chat) b22).title : str;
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
                            vg0Var.setAnimatedEmojiDrawable(pn.m(mfe.w0, j4, null, 3));
                        } else {
                            message = message4;
                            vg0Var.setImageDrawable(jx4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        m4eVar.s = j4eVar.a() == n4eVar.O;
        m4eVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = ord.A6;
        textPaint5.setColor(ord.u0(i6, krdVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(ord.q1(0.6f, ord.u0(i6, krdVar)));
        int M = n4eVar.M - an.M(40.0f);
        String e1 = message2 != null ? qo6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        m4eVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - an.M(26.0f)) - m4eVar.f.getWidth()) - an.M(6.0f)) - (m4eVar.n ? an.M(18.0f) : 0)) - (m4eVar.r ? an.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = n4eVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                vh7 vh7Var2 = new vh7(i3, message2, false, false);
                CharSequence charSequence2 = vh7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = vh7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !vh7Var2.k.out) {
                    long F1 = vh7.F1(message2.from_id);
                    if (F1 > 0) {
                        TLRPC.User b23 = kq7.w1(i3).b2(Long.valueOf(F1));
                        if (b23 != null) {
                            str2 = zfe.k(b23, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (F1 < 0 && F1 != j && (O0 = kq7.w1(i3).O0(Long.valueOf(-F1))) != null) {
                            str2 = O0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = p24.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(n4eVar.P)) {
            if (n4eVar.m(j4eVar)) {
                CharSequence y1 = an.y1(replace2, n4eVar.P, krdVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = n4eVar.e(j4eVar);
                String p = e instanceof TLRPC.User ? zfe.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? yg2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(n4eVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = n4eVar.e(j4eVar);
                    sb.append(e2 instanceof TLRPC.User ? zfe.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? yg2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder y12 = an.y1(sb.toString(), n4eVar.P, krdVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = p24.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m4eVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = m4eVar.h;
        int measureText = M - (str4 != null ? ((int) n4eVar.t0.measureText(str4)) + an.M(22.0f) : 0);
        m4eVar.e = xjb.c(m, textPaint6, Math.max(1, measureText), alignment, an.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (m4eVar.n && m4eVar.w == null) {
            m4eVar.w = m4eVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (m4eVar.r && m4eVar.x == null) {
            m4eVar.x = m4eVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        m4eVar.requestLayout();
        m4eVar.invalidate();
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        m4e m4eVar = new m4e(this.e, viewGroup.getContext());
        m4eVar.setLayoutParams(new bp9(-1, -2));
        return new yn9(m4eVar);
    }
}
