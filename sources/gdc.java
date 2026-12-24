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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gdc extends ai9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ ldc e;

    public gdc(ldc ldcVar) {
        this.e = ldcVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        bi9 bi9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = bi9Var.canScrollVertically(-1);
        kw7.a(new u62(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        bi9Var.B0(0);
    }

    @Override // gi9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        hdc hdcVar = (hdc) arrayList.get(i);
        kdc kdcVar = (kdc) cj9Var.a;
        boolean z = i < arrayList.size() - 1;
        kdcVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = hdcVar.a;
        kdcVar.c = z;
        ldc ldcVar = kdcVar.y;
        int i3 = ldcVar.a;
        TextPaint textPaint3 = ldcVar.o0;
        boolean z2 = ldcVar.c;
        boolean z3 = ldcVar.d;
        TextPaint textPaint4 = ldcVar.p0;
        long j2 = ldcVar.b;
        TextPaint textPaint5 = ldcVar.n0;
        k0c k0cVar = ldcVar.e;
        pk7 u1 = pk7.u1(i3);
        mf0 mf0Var = kdcVar.a;
        mf0Var.setAnimatedEmojiDrawable(null);
        mf0Var.c();
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        mf0Var.setRoundRadius(0);
        int u0 = p0c.u0(p0c.s6, k0cVar);
        mf0Var.setColorFilter(null);
        g4a g4aVar = hdcVar.b;
        if (g4aVar != null) {
            String f = ldcVar.f(g4aVar.a);
            fc7 fc7Var = g4aVar.d;
            TLRPC.Message message3 = fc7Var != null ? fc7Var.k : null;
            i2 = (int) g4aVar.f;
            kdcVar.n = false;
            kdcVar.r = g4aVar.b;
            ad0 ad0Var = new ad0((k0c) null);
            mf0Var.setRoundRadius(bm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (g4aVar.a == znc.h(i3).e()) {
                ad0Var.f(22);
                ad0Var.p = 0.38f;
                mf0Var.setImageDrawable(ad0Var);
            } else {
                long j3 = g4aVar.a;
                if (j3 == 2666000) {
                    ad0Var.f(21);
                    ad0Var.p = 0.38f;
                    mf0Var.setImageDrawable(ad0Var);
                } else {
                    TLObject Z1 = j3 > 0 ? u1.Z1(Long.valueOf(j3)) : u1.M0(Long.valueOf(-j3));
                    ad0Var.o(Z1);
                    mf0Var.g(Z1, ad0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = wi6.M0(2131743461, null);
                if (z3) {
                    ad0 ad0Var2 = new ad0((k0c) null);
                    ad0Var2.f(1);
                    ad0Var2.p = 0.38f;
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    mf0Var.setImageDrawable(ad0Var2);
                } else {
                    mf0Var.setImageResource(R.drawable.other_chats);
                    mf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) u1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((fc7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) u1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                kdcVar.n = u1.r2(ldcVar.b, 0L, null);
                kdcVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                kdcVar.n = u1.r2(ldcVar.b, tL_forumTopic.id, null);
                kdcVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = qi3.n(tL_forumTopic.from_id);
                    TLObject Z12 = n > 0 ? u1.Z1(Long.valueOf(n)) : u1.M0(Long.valueOf(-n));
                    ad0 ad0Var3 = new ad0((k0c) null);
                    ad0Var3.o(Z12);
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    mf0Var.g(Z12, ad0Var3);
                    str = Z12 instanceof TLRPC.User ? moc.r((TLRPC.User) Z12) : Z12 instanceof TLRPC.Chat ? ((TLRPC.Chat) Z12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        mf0Var.setImageResource(R.drawable.msg_filled_general);
                        mf0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            mf0Var.setAnimatedEmojiDrawable(qm.m(znc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            mf0Var.setImageDrawable(ps4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        kdcVar.s = hdcVar.a() == ldcVar.L;
        kdcVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = p0c.A6;
        textPaint5.setColor(p0c.u0(i6, k0cVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(p0c.p1(0.6f, p0c.u0(i6, k0cVar)));
        int M = ldcVar.J - bm.M(40.0f);
        String e1 = message2 != null ? wi6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        kdcVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - bm.M(26.0f)) - kdcVar.f.getWidth()) - bm.M(6.0f)) - (kdcVar.n ? bm.M(18.0f) : 0)) - (kdcVar.r ? bm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = ldcVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                fc7 fc7Var2 = new fc7(i3, message2, false, false);
                CharSequence charSequence2 = fc7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = fc7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !fc7Var2.k.out) {
                    long F1 = fc7.F1(message2.from_id);
                    if (F1 > 0) {
                        TLRPC.User Z13 = pk7.u1(i3).Z1(Long.valueOf(F1));
                        if (Z13 != null) {
                            str2 = moc.k(Z13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (F1 < 0 && F1 != j && (M0 = pk7.u1(i3).M0(Long.valueOf(-F1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = sy3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(ldcVar.M)) {
            if (ldcVar.m(hdcVar)) {
                CharSequence y1 = bm.y1(replace2, ldcVar.M, k0cVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = ldcVar.e(hdcVar);
                String p = e instanceof TLRPC.User ? moc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(ldcVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = ldcVar.e(hdcVar);
                    sb.append(e2 instanceof TLRPC.User ? moc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder y12 = bm.y1(sb.toString(), ldcVar.M, k0cVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = sy3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        kdcVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = kdcVar.h;
        int measureText = M - (str4 != null ? ((int) ldcVar.q0.measureText(str4)) + bm.M(22.0f) : 0);
        kdcVar.e = gcb.c(m, textPaint6, Math.max(1, measureText), alignment, bm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (kdcVar.n && kdcVar.w == null) {
            kdcVar.w = kdcVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (kdcVar.r && kdcVar.x == null) {
            kdcVar.x = kdcVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        kdcVar.requestLayout();
        kdcVar.invalidate();
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        kdc kdcVar = new kdc(this.e, viewGroup.getContext());
        kdcVar.setLayoutParams(new oi9(-1, -2));
        return new lh9(kdcVar);
    }
}
