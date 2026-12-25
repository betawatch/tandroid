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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ujc extends tn9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ zjc e;

    public ujc(zjc zjcVar) {
        this.e = zjcVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        un9 un9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = un9Var.canScrollVertically(-1);
        wd8.a(new x82(this, arrayList, (byte) 7), true).c(this);
        if (canScrollVertically) {
            return;
        }
        un9Var.B0(0);
    }

    @Override // zn9
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
        vjc vjcVar = (vjc) arrayList.get(i);
        yjc yjcVar = (yjc) vo9Var.a;
        boolean z = i < arrayList.size() - 1;
        yjcVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = vjcVar.a;
        yjcVar.c = z;
        zjc zjcVar = yjcVar.y;
        int i3 = zjcVar.a;
        TextPaint textPaint3 = zjcVar.r0;
        boolean z2 = zjcVar.c;
        boolean z3 = zjcVar.d;
        TextPaint textPaint4 = zjcVar.s0;
        long j2 = zjcVar.b;
        TextPaint textPaint5 = zjcVar.q0;
        z6c z6cVar = zjcVar.e;
        cq7 w1 = cq7.w1(i3);
        yg0 yg0Var = yjcVar.a;
        yg0Var.setAnimatedEmojiDrawable(null);
        yg0Var.c();
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        yg0Var.setRoundRadius(0);
        int u0 = d7c.u0(d7c.s6, z6cVar);
        yg0Var.setColorFilter(null);
        paa paaVar = vjcVar.b;
        if (paaVar != null) {
            String f = zjcVar.f(paaVar.a);
            qh7 qh7Var = paaVar.d;
            TLRPC.Message message3 = qh7Var != null ? qh7Var.k : null;
            i2 = (int) paaVar.f;
            yjcVar.n = false;
            yjcVar.r = paaVar.b;
            le0 le0Var = new le0((z6c) null);
            yg0Var.setRoundRadius(cn.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (paaVar.a == yuc.h(i3).e()) {
                le0Var.f(22);
                le0Var.p = 0.38f;
                yg0Var.setImageDrawable(le0Var);
            } else {
                long j3 = paaVar.a;
                if (j3 == 2666000) {
                    le0Var.f(21);
                    le0Var.p = 0.38f;
                    yg0Var.setImageDrawable(le0Var);
                } else {
                    TLObject b2 = j3 > 0 ? w1.b2(Long.valueOf(j3)) : w1.O0(Long.valueOf(-j3));
                    le0Var.o(b2);
                    yg0Var.g(b2, le0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M0 = uo6.M0(2131743433, null);
                if (z3) {
                    le0 le0Var2 = new le0((z6c) null);
                    le0Var2.f(1);
                    le0Var2.p = 0.38f;
                    yg0Var.setRoundRadius(cn.M(10.0f));
                    yg0Var.setImageDrawable(le0Var2);
                } else {
                    yg0Var.setImageResource(R.drawable.other_chats);
                    yg0Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) w1.X.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((qh7) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) w1.W.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                yjcVar.n = w1.t2(zjcVar.b, 0L, null);
                yjcVar.r = false;
                str = M0;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                yjcVar.n = w1.t2(zjcVar.b, tL_forumTopic.id, null);
                yjcVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = im3.n(tL_forumTopic.from_id);
                    TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                    le0 le0Var3 = new le0((z6c) null);
                    le0Var3.o(b22);
                    yg0Var.setRoundRadius(cn.M(10.0f));
                    yg0Var.g(b22, le0Var3);
                    str = b22 instanceof TLRPC.User ? lvc.r((TLRPC.User) b22) : b22 instanceof TLRPC.Chat ? ((TLRPC.Chat) b22).title : str;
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
                            yg0Var.setAnimatedEmojiDrawable(rn.m(yuc.w0, j4, null, 3));
                        } else {
                            message = message4;
                            yg0Var.setImageDrawable(nx4.e(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        yjcVar.s = vjcVar.a() == zjcVar.O;
        yjcVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = d7c.A6;
        textPaint5.setColor(d7c.u0(i6, z6cVar));
        textPaint2.setColor(u0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(d7c.q1(0.6f, d7c.u0(i6, z6cVar)));
        int M = zjcVar.M - cn.M(40.0f);
        String e1 = message2 != null ? uo6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        yjcVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - cn.M(26.0f)) - yjcVar.f.getWidth()) - cn.M(6.0f)) - (yjcVar.n ? cn.M(18.0f) : 0)) - (yjcVar.r ? cn.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = zjcVar.p0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                qh7 qh7Var2 = new qh7(i3, message2, false, false);
                CharSequence charSequence2 = qh7Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = qh7Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !qh7Var2.k.out) {
                    long F1 = qh7.F1(message2.from_id);
                    if (F1 > 0) {
                        TLRPC.User b23 = cq7.w1(i3).b2(Long.valueOf(F1));
                        if (b23 != null) {
                            str2 = lvc.k(b23, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (F1 < 0 && F1 != j && (O0 = cq7.w1(i3).O0(Long.valueOf(-F1))) != null) {
                            str2 = O0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = s24.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(zjcVar.P)) {
            if (zjcVar.m(vjcVar)) {
                CharSequence y1 = cn.y1(replace2, zjcVar.P, z6cVar);
                if (y1 != null) {
                    replace2 = y1;
                }
            } else {
                TLObject e = zjcVar.e(vjcVar);
                String p = e instanceof TLRPC.User ? lvc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? fh2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(zjcVar.P)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = zjcVar.e(vjcVar);
                    sb.append(e2 instanceof TLRPC.User ? lvc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? fh2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder y12 = cn.y1(sb.toString(), zjcVar.P, z6cVar);
                    if (y12 != null) {
                        m = y12;
                    }
                }
            }
        }
        CharSequence m2 = s24.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        yjcVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = yjcVar.h;
        int measureText = M - (str4 != null ? ((int) zjcVar.t0.measureText(str4)) + cn.M(22.0f) : 0);
        yjcVar.e = fjb.c(m, textPaint6, Math.max(1, measureText), alignment, cn.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (yjcVar.n && yjcVar.w == null) {
            yjcVar.w = yjcVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (yjcVar.r && yjcVar.x == null) {
            yjcVar.x = yjcVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        yjcVar.requestLayout();
        yjcVar.invalidate();
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        yjc yjcVar = new yjc(this.e, viewGroup.getContext());
        yjcVar.setLayoutParams(new ho9(-1, -2));
        return new en9(yjcVar);
    }
}
