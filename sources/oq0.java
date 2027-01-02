// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oq0 extends z79 {
    public final /* synthetic */ byte c;
    public Object d;
    public Object e;
    public Object f;

    public oq0(d22 d22Var, Context context) {
        this.c = (byte) 2;
        this.f = d22Var;
        this.d = new ArrayList();
        this.e = context;
    }

    @Override // d89
    public final void B(f89 f89Var) {
        switch (this.c) {
            case 1:
                ((z79) this.d).B(new lz0(this, f89Var));
                break;
            default:
                super.B(f89Var);
                break;
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 0:
                return true;
            case 1:
                return ((z79) this.d).D(z89Var);
            case 2:
                return z89Var.f == 0;
            default:
                return true;
        }
    }

    public final void E(ArrayList arrayList, boolean z) {
        a89 a89Var = ((d7f) this.f).r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = a89Var.canScrollVertically(-1);
        vp7.a(new c52(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        a89Var.B0(0);
    }

    public final void F(xj6 xj6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f;
        arrayList3.clear();
        for (int i = 0; i < xj6Var.m(); i++) {
            igb igbVar = (igb) xj6Var.n(i);
            for (int i2 = 0; i2 < igbVar.commands.size(); i2++) {
                fgb fgbVar = igbVar.commands.get(i2);
                if (fgbVar != null && fgbVar.command != null) {
                    arrayList.add("/" + fgbVar.command);
                    arrayList2.add(fgbVar.description);
                    arrayList3.add(Boolean.valueOf(fgbVar.ephemeral));
                }
            }
        }
        f();
    }

    @Override // d89
    public final int b() {
        switch (this.c) {
        }
        return ((ArrayList) this.d).size();
    }

    @Override // d89
    public final int d(int i) {
        switch (this.c) {
            case 1:
                nz0 nz0Var = (nz0) this.f;
                if (i == (nz0Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((z79) this.d).d(i - (!nz0Var.I1 ? 1 : 0));
            case 2:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0440  */
    /* JADX WARN: Type inference failed for: r2v48, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, vf0] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        boolean z;
        TextPaint textPaint;
        int i2;
        String str;
        int i3;
        a9c a9cVar;
        String str2;
        CharSequence charSequence;
        int i4;
        CharSequence charSequence2;
        CharSequence charSequence3;
        jlb O0;
        String str3;
        switch (this.c) {
            case 0:
                nq0 nq0Var = (nq0) z89Var.a;
                String str4 = (String) ((ArrayList) this.d).get(i);
                if (((Boolean) ((ArrayList) this.f).get(i)).booleanValue()) {
                    jm2 jm2Var = new jm2(R.drawable.mini_ephemeral_hidden_14, 0);
                    jm2Var.a(eve.u6);
                    jm2Var.n = 1;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                    spannableStringBuilder.append((CharSequence) " *");
                    spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    nq0Var.a.setText(spannableStringBuilder);
                } else {
                    nq0Var.a.setText(str4);
                }
                nq0Var.b.setText((CharSequence) ((ArrayList) this.e).get(i));
                nq0Var.c = str4;
                break;
            case 1:
                nz0 nz0Var = (nz0) this.f;
                if (i != (nz0Var.I1 ? b() - 1 : 0)) {
                    ((z79) this.d).t(z89Var, i - (!nz0Var.I1 ? 1 : 0));
                    break;
                }
                break;
            case 2:
                f4g f4gVar = (f4g) z89Var.a;
                f4gVar.d(1, false, false);
                f4gVar.setSize(((d22) this.f).N);
                f4gVar.e(((ArrayList) this.d).get(i), 1, 0, null);
                break;
            default:
                ArrayList arrayList = (ArrayList) this.d;
                z6f z6fVar = (z6f) arrayList.get(i);
                c7f c7fVar = (c7f) z89Var.a;
                boolean z2 = i < arrayList.size() - 1;
                c7fVar.getClass();
                xvb xvbVar = z6fVar.a;
                c7fVar.c = z2;
                d7f d7fVar = c7fVar.y;
                int i5 = d7fVar.a;
                TextPaint textPaint2 = d7fVar.r0;
                boolean z3 = d7fVar.c;
                boolean z4 = d7fVar.d;
                TextPaint textPaint3 = d7fVar.s0;
                long j = d7fVar.b;
                TextPaint textPaint4 = d7fVar.q0;
                ave aveVar = d7fVar.e;
                rd7 w1 = rd7.w1(i5);
                ?? r6 = c7fVar.a;
                r6.setAnimatedEmojiDrawable(null);
                r6.c();
                r6.setScaleX(1.0f);
                r6.setScaleY(1.0f);
                r6.setRoundRadius(0);
                int u0 = eve.u0(eve.s6, aveVar);
                r6.setColorFilter(null);
                gt9 gt9Var = z6fVar.b;
                if (gt9Var != null) {
                    String f = d7fVar.f(gt9Var.a);
                    n57 n57Var = gt9Var.d;
                    a9c a9cVar2 = n57Var != null ? n57Var.k : null;
                    int i6 = (int) gt9Var.f;
                    c7fVar.n = false;
                    c7fVar.r = gt9Var.b;
                    md0 md0Var = new md0((ave) null);
                    r6.setRoundRadius(pm.M(10.0f));
                    z = z4;
                    textPaint = textPaint2;
                    if (gt9Var.a == yhf.h(i5).e()) {
                        md0Var.f(22);
                        md0Var.p = 0.38f;
                        r6.setImageDrawable(md0Var);
                    } else {
                        long j2 = gt9Var.a;
                        if (j2 == 2666000) {
                            md0Var.f(21);
                            md0Var.p = 0.38f;
                            r6.setImageDrawable(md0Var);
                        } else {
                            TLObject b2 = j2 > 0 ? w1.b2(Long.valueOf(j2)) : w1.O0(Long.valueOf(-j2));
                            md0Var.q(b2);
                            r6.h(b2, md0Var);
                        }
                    }
                    a9cVar = a9cVar2;
                    i3 = i6;
                    i2 = u0;
                    str = f;
                } else {
                    z = z4;
                    textPaint = textPaint2;
                    if (xvbVar == null) {
                        String M0 = md6.M0(2131743335, null);
                        if (z) {
                            md0 md0Var2 = new md0((ave) null);
                            md0Var2.f(1);
                            md0Var2.p = 0.38f;
                            r6.setRoundRadius(pm.M(10.0f));
                            r6.setImageDrawable(md0Var2);
                            i2 = u0;
                        } else {
                            r6.setImageResource(R.drawable.other_chats);
                            i2 = u0;
                            r6.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        ArrayList arrayList2 = (ArrayList) w1.X.f(j);
                        a9cVar = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((n57) arrayList2.get(0)).k;
                        krb krbVar = (krb) w1.W.f(j);
                        int i7 = krbVar != null ? krbVar.unread_count : 0;
                        c7fVar.n = w1.t2(d7fVar.b, 0L, null);
                        c7fVar.r = false;
                        str = M0;
                        i3 = i7;
                    } else {
                        i2 = u0;
                        String str5 = xvbVar.title;
                        a9c a9cVar3 = xvbVar.topMessage;
                        int i8 = xvbVar.unread_count;
                        str = str5;
                        c7fVar.n = w1.t2(d7fVar.b, xvbVar.id, null);
                        c7fVar.r = xvbVar.pinned;
                        if (z3) {
                            long n = pth.n(xvbVar.from_id);
                            TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                            md0 md0Var3 = new md0((ave) null);
                            md0Var3.q(b22);
                            r6.setRoundRadius(pm.M(10.0f));
                            r6.h(b22, md0Var3);
                            str = b22 instanceof w8d ? hif.r((w8d) b22) : b22 instanceof jlb ? ((jlb) b22).title : str;
                        } else if (xvbVar.id == 1) {
                            r6.setImageResource(R.drawable.msg_filled_general);
                            r6.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        } else {
                            long j3 = xvbVar.icon_emoji_id;
                            if (j3 != 0) {
                                r6.setAnimatedEmojiDrawable(en.m(yhf.w0, j3, null, 3));
                            } else {
                                r6.setImageDrawable(dp4.e(xvbVar));
                            }
                        }
                        i3 = i8;
                        a9cVar = a9cVar3;
                    }
                }
                c7fVar.s = z6fVar.a() == d7fVar.O;
                c7fVar.h = i3 > 0 ? i3 > 999 ? "999+" : String.valueOf(i3) : null;
                int i9 = eve.A6;
                textPaint4.setColor(eve.u0(i9, aveVar));
                TextPaint textPaint5 = textPaint;
                textPaint5.setColor(i2);
                textPaint3.setColor(eve.q1(0.6f, eve.u0(i9, aveVar)));
                int M = d7fVar.M - pm.M(40.0f);
                CharSequence charSequence4 = "";
                String e1 = a9cVar != null ? md6.e1(a9cVar.date) : "";
                int ceil = (int) Math.ceil(textPaint5.measureText(e1));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                c7fVar.f = new StaticLayout(e1, textPaint5, ceil, alignment, 1.0f, 0.0f, false);
                int M2 = ((((M - pm.M(26.0f)) - c7fVar.f.getWidth()) - pm.M(6.0f)) - (c7fVar.n ? pm.M(18.0f) : 0)) - (c7fVar.r ? pm.M(19.0f) : 0);
                String replace = str == null ? "" : str.toString().replace('\n', ' ');
                int i10 = (z3 || z) ? 0 : 1;
                HashMap hashMap = d7fVar.p0;
                if (a9cVar != null) {
                    long j4 = ((a9cVar.id << 1) ^ (a9cVar.dialog_id * 31)) ^ i10;
                    CharSequence charSequence5 = (CharSequence) hashMap.get(Long.valueOf(j4));
                    if (charSequence5 != null) {
                        charSequence4 = charSequence5;
                    } else {
                        n57 n57Var2 = new n57(i5, a9cVar, false, false);
                        CharSequence charSequence6 = n57Var2.z;
                        if (charSequence6 == null) {
                            charSequence6 = n57Var2.v;
                        }
                        if (charSequence6 == null) {
                            i4 = i10;
                        } else {
                            i4 = i10;
                            charSequence4 = charSequence6.toString().replace('\n', ' ');
                        }
                        if (i4 == 0 || n57Var2.k.out) {
                            charSequence2 = charSequence4;
                        } else {
                            charSequence2 = charSequence4;
                            long G1 = n57.G1(a9cVar.from_id);
                            if (G1 > 0) {
                                w8d b23 = rd7.w1(i5).b2(Long.valueOf(G1));
                                if (b23 != null) {
                                    str3 = hif.k(b23, true);
                                    if (!TextUtils.isEmpty(str3)) {
                                        charSequence3 = TextUtils.concat(str3, ": ", charSequence2);
                                        charSequence4 = lw3.m(charSequence3, textPaint3.getFontMetricsInt(), false, null, 0);
                                        hashMap.put(Long.valueOf(j4), charSequence4);
                                    }
                                }
                                str3 = null;
                                if (!TextUtils.isEmpty(str3)) {
                                }
                            } else {
                                if (G1 < 0 && G1 != j && (O0 = rd7.w1(i5).O0(Long.valueOf(-G1))) != null) {
                                    str3 = O0.title;
                                    if (!TextUtils.isEmpty(str3)) {
                                    }
                                }
                                str3 = null;
                                if (!TextUtils.isEmpty(str3)) {
                                }
                            }
                        }
                        charSequence3 = charSequence2;
                        charSequence4 = lw3.m(charSequence3, textPaint3.getFontMetricsInt(), false, null, 0);
                        hashMap.put(Long.valueOf(j4), charSequence4);
                    }
                }
                if (!TextUtils.isEmpty(d7fVar.P)) {
                    if (!d7fVar.m(z6fVar)) {
                        TLObject e = d7fVar.e(z6fVar);
                        String p = e instanceof w8d ? hif.p((w8d) e) : e instanceof jlb ? lc2.K(false, (jlb) e) : null;
                        if (p != null && p.toLowerCase().contains(d7fVar.P)) {
                            StringBuilder sb = new StringBuilder("@");
                            TLObject e2 = d7fVar.e(z6fVar);
                            sb.append(e2 instanceof w8d ? hif.p((w8d) e2) : e2 instanceof jlb ? lc2.K(false, (jlb) e2) : null);
                            SpannableStringBuilder y1 = pm.y1(sb.toString(), d7fVar.P, aveVar);
                            if (y1 != null) {
                                String str6 = replace;
                                charSequence = y1;
                                str2 = str6;
                                CharSequence m = lw3.m(str2, textPaint4.getFontMetricsInt(), false, null, 0);
                                float max = Math.max(0, M2);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                c7fVar.d = new StaticLayout(TextUtils.ellipsize(m, textPaint4, max, truncateAt), textPaint4, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
                                String str7 = c7fVar.h;
                                int measureText = M - (str7 == null ? ((int) d7fVar.t0.measureText(str7)) + pm.M(22.0f) : 0);
                                c7fVar.e = pya.c(charSequence, textPaint3, Math.max(1, measureText), alignment, pm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
                                if (c7fVar.n && c7fVar.w == null) {
                                    c7fVar.w = c7fVar.getContext().getDrawable(R.drawable.list_mute).mutate();
                                }
                                if (c7fVar.r && c7fVar.x == null) {
                                    c7fVar.x = c7fVar.getContext().getDrawable(R.drawable.list_pin).mutate();
                                }
                                c7fVar.requestLayout();
                                c7fVar.invalidate();
                                break;
                            }
                        }
                    } else {
                        ?? y12 = pm.y1(replace, d7fVar.P, aveVar);
                        if (y12 != null) {
                            replace = y12;
                        }
                    }
                }
                str2 = replace;
                charSequence = charSequence4;
                CharSequence m2 = lw3.m(str2, textPaint4.getFontMetricsInt(), false, null, 0);
                float max2 = Math.max(0, M2);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                c7fVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint4, max2, truncateAt2), textPaint4, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
                String str72 = c7fVar.h;
                int measureText2 = M - (str72 == null ? ((int) d7fVar.t0.measureText(str72)) + pm.M(22.0f) : 0);
                c7fVar.e = pya.c(charSequence, textPaint3, Math.max(1, measureText2), alignment, pm.M(1.0f), truncateAt2, Math.max(1, measureText2), 2, true);
                if (c7fVar.n) {
                    c7fVar.w = c7fVar.getContext().getDrawable(R.drawable.list_mute).mutate();
                }
                if (c7fVar.r) {
                    c7fVar.x = c7fVar.getContext().getDrawable(R.drawable.list_pin).mutate();
                }
                c7fVar.requestLayout();
                c7fVar.invalidate();
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                Context context = viewGroup.getContext();
                nq0 nq0Var = new nq0(context);
                nq0Var.setOrientation(0);
                nq0Var.setPadding(pm.M(16.0f), pm.M(8.0f), pm.M(16.0f), pm.M(8.0f));
                ac acVar = new ac(context, (byte) 17);
                nq0Var.b = acVar;
                jq7.i(acVar);
                acVar.setTextSize(1, 16.0f);
                int i2 = eve.A6;
                fwe.X(acVar, i2, null);
                acVar.setTag(Integer.valueOf(i2));
                acVar.setMaxLines(2);
                acVar.setEllipsize(TextUtils.TruncateAt.END);
                nq0Var.addView(acVar, f2i.q(-1, -2, 1.0f, 16, 0, 0, pm.M(8.0f), 0));
                TextView textView = new TextView(context);
                nq0Var.a = textView;
                textView.setTextSize(1, 14.0f);
                int i3 = eve.s6;
                fwe.X(textView, i3, null);
                textView.setTag(Integer.valueOf(i3));
                nq0Var.addView(textView, f2i.p(-2, -2, 0.0f, 16));
                nq0Var.setLayoutParams(new l89(-1, -2));
                return new k79(nq0Var);
            case 1:
                return i == -1000 ? new k79(new wb((nz0) this.f, (Context) this.e)) : ((z79) this.d).x(viewGroup, i);
            case 2:
                c22 c22Var = new c22(this, (Context) this.e);
                c22Var.b = false;
                return new k79(c22Var);
            default:
                c7f c7fVar = new c7f((d7f) this.f, viewGroup.getContext());
                c7fVar.setLayoutParams(new l89(-1, -2));
                return new k79(c7fVar);
        }
    }

    public oq0(nz0 nz0Var, z79 z79Var, Context context) {
        this.c = (byte) 1;
        this.f = nz0Var;
        this.d = z79Var;
        this.e = context;
    }

    public oq0(d7f d7fVar) {
        this.c = (byte) 3;
        this.f = d7fVar;
        this.d = new ArrayList();
    }
}
