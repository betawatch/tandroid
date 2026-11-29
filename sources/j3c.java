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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j3c extends t99 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ o3c e;

    public j3c(o3c o3cVar) {
        this.e = o3cVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        u99 u99Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = u99Var.canScrollVertically(-1);
        l08.a(new l62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        u99Var.x0(0);
    }

    @Override // aa9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        k3c k3cVar = (k3c) arrayList.get(i);
        n3c n3cVar = (n3c) xa9Var.a;
        boolean z = i < arrayList.size() - 1;
        n3cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = k3cVar.a;
        n3cVar.c = z;
        o3c o3cVar = n3cVar.y;
        int i3 = o3cVar.a;
        TextPaint textPaint3 = o3cVar.o0;
        boolean z2 = o3cVar.c;
        boolean z3 = o3cVar.d;
        TextPaint textPaint4 = o3cVar.p0;
        long j2 = o3cVar.b;
        TextPaint textPaint5 = o3cVar.n0;
        wqb wqbVar = o3cVar.e;
        ye7 t1 = ye7.t1(i3);
        df0 df0Var = n3cVar.a;
        df0Var.setAnimatedEmojiDrawable(null);
        df0Var.b();
        df0Var.setScaleX(1.0f);
        df0Var.setScaleY(1.0f);
        df0Var.setRoundRadius(0);
        int v0 = brb.v0(brb.y6, wqbVar);
        df0Var.setColorFilter(null);
        fw9 fw9Var = k3cVar.b;
        if (fw9Var != null) {
            String f = o3cVar.f(fw9Var.a);
            s67 s67Var = fw9Var.d;
            TLRPC.Message message3 = s67Var != null ? s67Var.k : null;
            i2 = (int) fw9Var.f;
            n3cVar.n = false;
            n3cVar.r = fw9Var.b;
            rc0 rc0Var = new rc0((wqb) null);
            df0Var.setRoundRadius(hm.L(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (fw9Var.a == aec.h(i3).e()) {
                rc0Var.f(22);
                rc0Var.p = 0.38f;
                df0Var.setImageDrawable(rc0Var);
            } else {
                long j3 = fw9Var.a;
                if (j3 == 2666000) {
                    rc0Var.f(21);
                    rc0Var.p = 0.38f;
                    df0Var.setImageDrawable(rc0Var);
                } else {
                    TLObject Y1 = j3 > 0 ? t1.Y1(Long.valueOf(j3)) : t1.N0(Long.valueOf(-j3));
                    rc0Var.o(Y1);
                    df0Var.g(Y1, rc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M0 = nd6.M0(2131743607, null);
                if (z3) {
                    rc0 rc0Var2 = new rc0((wqb) null);
                    rc0Var2.f(1);
                    rc0Var2.p = 0.38f;
                    df0Var.setRoundRadius(hm.L(10.0f));
                    df0Var.setImageDrawable(rc0Var2);
                } else {
                    df0Var.setImageResource(R.drawable.other_chats);
                    df0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) t1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((s67) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) t1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                n3cVar.n = t1.q2(o3cVar.b, 0L, null);
                n3cVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                n3cVar.n = t1.q2(o3cVar.b, tL_forumTopic.id, null);
                n3cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = fh3.n(tL_forumTopic.from_id);
                    TLObject Y12 = n > 0 ? t1.Y1(Long.valueOf(n)) : t1.N0(Long.valueOf(-n));
                    rc0 rc0Var3 = new rc0((wqb) null);
                    rc0Var3.o(Y12);
                    df0Var.setRoundRadius(hm.L(10.0f));
                    df0Var.g(Y12, rc0Var3);
                    str = Y12 instanceof TLRPC.User ? nec.r((TLRPC.User) Y12) : Y12 instanceof TLRPC.Chat ? ((TLRPC.Chat) Y12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        df0Var.setImageResource(R.drawable.msg_filled_general);
                        df0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            df0Var.setAnimatedEmojiDrawable(wm.m(aec.t0, j4, null, 3));
                        } else {
                            message = message4;
                            df0Var.setImageDrawable(up4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        n3cVar.s = k3cVar.a() == o3cVar.L;
        n3cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = brb.G6;
        textPaint5.setColor(brb.v0(i6, wqbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(brb.p1(0.6f, brb.v0(i6, wqbVar)));
        int L = o3cVar.J - hm.L(40.0f);
        String e1 = message2 != null ? nd6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        n3cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int L2 = ((((L - hm.L(26.0f)) - n3cVar.f.getWidth()) - hm.L(6.0f)) - (n3cVar.n ? hm.L(18.0f) : 0)) - (n3cVar.r ? hm.L(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = o3cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                s67 s67Var2 = new s67(i3, message2, false, false);
                CharSequence charSequence2 = s67Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = s67Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !s67Var2.k.out) {
                    long B1 = s67.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User Y13 = ye7.t1(i3).Y1(Long.valueOf(B1));
                        if (Y13 != null) {
                            str2 = nec.k(Y13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (B1 < 0 && B1 != j && (N0 = ye7.t1(i3).N0(Long.valueOf(-B1))) != null) {
                            str2 = N0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = uw3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(o3cVar.M)) {
            if (o3cVar.m(k3cVar)) {
                CharSequence u1 = hm.u1(replace2, o3cVar.M, wqbVar);
                if (u1 != null) {
                    replace2 = u1;
                }
            } else {
                TLObject e = o3cVar.e(k3cVar);
                String p = e instanceof TLRPC.User ? nec.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? de2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(o3cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = o3cVar.e(k3cVar);
                    sb.append(e2 instanceof TLRPC.User ? nec.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? de2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder u12 = hm.u1(sb.toString(), o3cVar.M, wqbVar);
                    if (u12 != null) {
                        m = u12;
                    }
                }
            }
        }
        CharSequence m2 = uw3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, L2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        n3cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, L2), alignment, 1.0f, 0.0f, false);
        String str4 = n3cVar.h;
        int measureText = L - (str4 != null ? ((int) o3cVar.q0.measureText(str4)) + hm.L(22.0f) : 0);
        n3cVar.e = i3b.c(m, textPaint6, Math.max(1, measureText), alignment, hm.L(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (n3cVar.n && n3cVar.w == null) {
            n3cVar.w = n3cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (n3cVar.r && n3cVar.x == null) {
            n3cVar.x = n3cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        n3cVar.requestLayout();
        n3cVar.invalidate();
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        n3c n3cVar = new n3c(this.e, viewGroup.getContext());
        n3cVar.setLayoutParams(new ja9(-1, -2));
        return new e99(n3cVar);
    }
}
