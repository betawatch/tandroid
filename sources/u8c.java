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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u8c extends gf9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ z8c e;

    public u8c(z8c z8cVar) {
        this.e = z8cVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        hf9 hf9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = hf9Var.canScrollVertically(-1);
        x58.a(new d72(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        hf9Var.z0(0);
    }

    @Override // mf9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        v8c v8cVar = (v8c) arrayList.get(i);
        y8c y8cVar = (y8c) ig9Var.a;
        boolean z = i < arrayList.size() - 1;
        y8cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = v8cVar.a;
        y8cVar.c = z;
        z8c z8cVar = y8cVar.y;
        int i3 = z8cVar.a;
        TextPaint textPaint3 = z8cVar.o0;
        boolean z2 = z8cVar.c;
        boolean z3 = z8cVar.d;
        TextPaint textPaint4 = z8cVar.p0;
        long j2 = z8cVar.b;
        TextPaint textPaint5 = z8cVar.n0;
        iwb iwbVar = z8cVar.e;
        xi7 s1 = xi7.s1(i3);
        lf0 lf0Var = y8cVar.a;
        lf0Var.setAnimatedEmojiDrawable(null);
        lf0Var.c();
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
        lf0Var.setRoundRadius(0);
        int w0 = nwb.w0(nwb.y6, iwbVar);
        lf0Var.setColorFilter(null);
        j1a j1aVar = v8cVar.b;
        if (j1aVar != null) {
            String f = z8cVar.f(j1aVar.a);
            pa7 pa7Var = j1aVar.d;
            TLRPC.Message message3 = pa7Var != null ? pa7Var.k : null;
            i2 = (int) j1aVar.f;
            y8cVar.n = false;
            y8cVar.r = j1aVar.b;
            zc0 zc0Var = new zc0((iwb) null);
            lf0Var.setRoundRadius(bm.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (j1aVar.a == njc.h(i3).e()) {
                zc0Var.f(22);
                zc0Var.p = 0.38f;
                lf0Var.setImageDrawable(zc0Var);
            } else {
                long j3 = j1aVar.a;
                if (j3 == 2666000) {
                    zc0Var.f(21);
                    zc0Var.p = 0.38f;
                    lf0Var.setImageDrawable(zc0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    zc0Var.o(X1);
                    lf0Var.g(X1, zc0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = kh6.M0(2131743572, null);
                if (z3) {
                    zc0 zc0Var2 = new zc0((iwb) null);
                    zc0Var2.f(1);
                    zc0Var2.p = 0.38f;
                    lf0Var.setRoundRadius(bm.M(10.0f));
                    lf0Var.setImageDrawable(zc0Var2);
                } else {
                    lf0Var.setImageResource(R.drawable.other_chats);
                    lf0Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.U.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((pa7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                y8cVar.n = s1.p2(z8cVar.b, 0L, null);
                y8cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                y8cVar.n = s1.p2(z8cVar.b, tL_forumTopic.id, null);
                y8cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = gi3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    zc0 zc0Var3 = new zc0((iwb) null);
                    zc0Var3.o(X12);
                    lf0Var.setRoundRadius(bm.M(10.0f));
                    lf0Var.g(X12, zc0Var3);
                    str = X12 instanceof TLRPC.User ? bkc.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        lf0Var.setImageResource(R.drawable.msg_filled_general);
                        lf0Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            lf0Var.setAnimatedEmojiDrawable(qm.m(njc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            lf0Var.setImageDrawable(bs4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        y8cVar.s = v8cVar.a() == z8cVar.L;
        y8cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = nwb.G6;
        textPaint5.setColor(nwb.w0(i6, iwbVar));
        textPaint2.setColor(w0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(nwb.r1(0.6f, nwb.w0(i6, iwbVar)));
        int M = z8cVar.J - bm.M(40.0f);
        String e1 = message2 != null ? kh6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        y8cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - bm.M(26.0f)) - y8cVar.f.getWidth()) - bm.M(6.0f)) - (y8cVar.n ? bm.M(18.0f) : 0)) - (y8cVar.r ? bm.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = z8cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                pa7 pa7Var2 = new pa7(i3, message2, false, false);
                CharSequence charSequence2 = pa7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = pa7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !pa7Var2.k.out) {
                    long C1 = pa7.C1(message2.from_id);
                    if (C1 > 0) {
                        TLRPC.User X13 = xi7.s1(i3).X1(Long.valueOf(C1));
                        if (X13 != null) {
                            str2 = bkc.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (C1 < 0 && C1 != j && (M0 = xi7.s1(i3).M0(Long.valueOf(-C1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = dy3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(z8cVar.M)) {
            if (z8cVar.m(v8cVar)) {
                CharSequence x1 = bm.x1(replace2, z8cVar.M, iwbVar);
                if (x1 != null) {
                    replace2 = x1;
                }
            } else {
                TLObject e = z8cVar.e(v8cVar);
                String p = e instanceof TLRPC.User ? bkc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? we2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(z8cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = z8cVar.e(v8cVar);
                    sb.append(e2 instanceof TLRPC.User ? bkc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? we2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder x12 = bm.x1(sb.toString(), z8cVar.M, iwbVar);
                    if (x12 != null) {
                        m = x12;
                    }
                }
            }
        }
        CharSequence m2 = dy3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        y8cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = y8cVar.h;
        int measureText = M - (str4 != null ? ((int) z8cVar.q0.measureText(str4)) + bm.M(22.0f) : 0);
        y8cVar.e = z8b.c(m, textPaint6, Math.max(1, measureText), alignment, bm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (y8cVar.n && y8cVar.w == null) {
            y8cVar.w = y8cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (y8cVar.r && y8cVar.x == null) {
            y8cVar.x = y8cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        y8cVar.requestLayout();
        y8cVar.invalidate();
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        y8c y8cVar = new y8c(this.e, viewGroup.getContext());
        y8cVar.setLayoutParams(new uf9(-1, -2));
        return new re9(y8cVar);
    }
}
