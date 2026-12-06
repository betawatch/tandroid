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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a8c extends be9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ f8c e;

    public a8c(f8c f8cVar) {
        this.e = f8cVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ce9 ce9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ce9Var.canScrollVertically(-1);
        p48.a(new z62(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        ce9Var.z0(0);
    }

    @Override // ie9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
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
        b8c b8cVar = (b8c) arrayList.get(i);
        e8c e8cVar = (e8c) ef9Var.a;
        boolean z = i < arrayList.size() - 1;
        e8cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = b8cVar.a;
        e8cVar.c = z;
        f8c f8cVar = e8cVar.y;
        int i3 = f8cVar.a;
        TextPaint textPaint3 = f8cVar.o0;
        boolean z2 = f8cVar.c;
        boolean z3 = f8cVar.d;
        TextPaint textPaint4 = f8cVar.p0;
        long j2 = f8cVar.b;
        TextPaint textPaint5 = f8cVar.n0;
        nvb nvbVar = f8cVar.e;
        qh7 s1 = qh7.s1(i3);
        gf0 gf0Var = e8cVar.a;
        gf0Var.setAnimatedEmojiDrawable(null);
        gf0Var.c();
        gf0Var.setScaleX(1.0f);
        gf0Var.setScaleY(1.0f);
        gf0Var.setRoundRadius(0);
        int w0 = svb.w0(svb.y6, nvbVar);
        gf0Var.setColorFilter(null);
        o0a o0aVar = b8cVar.b;
        if (o0aVar != null) {
            String f = f8cVar.f(o0aVar.a);
            k97 k97Var = o0aVar.d;
            TLRPC.Message message3 = k97Var != null ? k97Var.k : null;
            i2 = (int) o0aVar.f;
            e8cVar.n = false;
            e8cVar.r = o0aVar.b;
            uc0 uc0Var = new uc0((nvb) null);
            gf0Var.setRoundRadius(ul.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (o0aVar.a == uic.h(i3).e()) {
                uc0Var.f(22);
                uc0Var.p = 0.38f;
                gf0Var.setImageDrawable(uc0Var);
            } else {
                long j3 = o0aVar.a;
                if (j3 == 2666000) {
                    uc0Var.f(21);
                    uc0Var.p = 0.38f;
                    gf0Var.setImageDrawable(uc0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    uc0Var.o(X1);
                    gf0Var.g(X1, uc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = fg6.M0(2131743581, null);
                if (z3) {
                    uc0 uc0Var2 = new uc0((nvb) null);
                    uc0Var2.f(1);
                    uc0Var2.p = 0.38f;
                    gf0Var.setRoundRadius(ul.M(10.0f));
                    gf0Var.setImageDrawable(uc0Var2);
                } else {
                    gf0Var.setImageResource(R.drawable.other_chats);
                    gf0Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((k97) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                e8cVar.n = s1.p2(f8cVar.b, 0L, null);
                e8cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                e8cVar.n = s1.p2(f8cVar.b, tL_forumTopic.id, null);
                e8cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = ai3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    uc0 uc0Var3 = new uc0((nvb) null);
                    uc0Var3.o(X12);
                    gf0Var.setRoundRadius(ul.M(10.0f));
                    gf0Var.g(X12, uc0Var3);
                    str = X12 instanceof TLRPC.User ? ijc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        gf0Var.setImageResource(R.drawable.msg_filled_general);
                        gf0Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            gf0Var.setAnimatedEmojiDrawable(jm.m(uic.t0, j4, null, 3));
                        } else {
                            message = message4;
                            gf0Var.setImageDrawable(vr4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        e8cVar.s = b8cVar.a() == f8cVar.L;
        e8cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = svb.G6;
        textPaint5.setColor(svb.w0(i6, nvbVar));
        textPaint2.setColor(w0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(svb.r1(0.6f, svb.w0(i6, nvbVar)));
        int M = f8cVar.J - ul.M(40.0f);
        String e1 = message2 != null ? fg6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        e8cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - ul.M(26.0f)) - e8cVar.f.getWidth()) - ul.M(6.0f)) - (e8cVar.n ? ul.M(18.0f) : 0)) - (e8cVar.r ? ul.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = f8cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                k97 k97Var2 = new k97(i3, message2, false, false);
                CharSequence charSequence2 = k97Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = k97Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !k97Var2.k.out) {
                    long C1 = k97.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = qh7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = ijc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = qh7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = yx3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(f8cVar.M)) {
            if (f8cVar.m(b8cVar)) {
                CharSequence w1 = ul.w1(replace2, f8cVar.M, nvbVar);
                if (w1 != null) {
                    replace2 = w1;
                }
            } else {
                TLObject e = f8cVar.e(b8cVar);
                String p = e instanceof TLRPC.User ? ijc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? se2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(f8cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = f8cVar.e(b8cVar);
                    sb.append(e2 instanceof TLRPC.User ? ijc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? se2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder w12 = ul.w1(sb.toString(), f8cVar.M, nvbVar);
                    if (w12 != null) {
                        m = w12;
                    }
                }
            }
        }
        CharSequence m2 = yx3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        e8cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = e8cVar.h;
        int measureText = M - (str4 != null ? ((int) f8cVar.q0.measureText(str4)) + ul.M(22.0f) : 0);
        e8cVar.e = d8b.c(m, textPaint6, Math.max(1, measureText), alignment, ul.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (e8cVar.n && e8cVar.w == null) {
            e8cVar.w = e8cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (e8cVar.r && e8cVar.x == null) {
            e8cVar.x = e8cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        e8cVar.requestLayout();
        e8cVar.invalidate();
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        e8c e8cVar = new e8c(this.e, viewGroup.getContext());
        e8cVar.setLayoutParams(new qe9(-1, -2));
        return new md9(e8cVar);
    }
}
