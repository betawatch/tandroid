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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rq0 extends qb9 {
    public final /* synthetic */ byte c;
    public Object d;
    public Object e;
    public Object f;

    public rq0(q22 q22Var, Context context) {
        this.c = (byte) 2;
        this.f = q22Var;
        this.d = new ArrayList();
        this.e = context;
    }

    @Override // vb9
    public final void B(xb9 xb9Var) {
        switch (this.c) {
            case 1:
                ((qb9) this.d).B(new qz0(this, xb9Var));
                break;
            default:
                super.B(xb9Var);
                break;
        }
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                return true;
            case 1:
                return ((qb9) this.d).D(rc9Var);
            case 2:
                return rc9Var.f == 0;
            default:
                return true;
        }
    }

    public final void E(ArrayList arrayList, boolean z) {
        rb9 rb9Var = ((b7f) this.f).r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = rb9Var.canScrollVertically(-1);
        f48.a(new p52(this, arrayList, (byte) 6), true).c(this);
        if (canScrollVertically) {
            return;
        }
        rb9Var.B0(0);
    }

    public final void F(bm6 bm6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f;
        arrayList3.clear();
        for (int i = 0; i < bm6Var.m(); i++) {
            qlb qlbVar = (qlb) bm6Var.n(i);
            for (int i2 = 0; i2 < qlbVar.commands.size(); i2++) {
                nlb nlbVar = qlbVar.commands.get(i2);
                if (nlbVar != null && nlbVar.command != null) {
                    arrayList.add("/" + nlbVar.command);
                    arrayList2.add(nlbVar.description);
                    arrayList3.add(Boolean.valueOf(nlbVar.ephemeral));
                }
            }
        }
        f();
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
        }
        return ((ArrayList) this.d).size();
    }

    @Override // vb9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                sz0 sz0Var = (sz0) this.f;
                if (i == (sz0Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((qb9) this.d).d(i - (!sz0Var.I1 ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, wf0] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        TextPaint textPaint;
        int i2;
        String str;
        int i3;
        fac facVar;
        String str2;
        CharSequence charSequence;
        int i4;
        CharSequence charSequence2;
        CharSequence charSequence3;
        iqb O0;
        String str3;
        switch (this.c) {
            case 0:
                qq0 qq0Var = (qq0) rc9Var.a;
                String str4 = (String) ((ArrayList) this.d).get(i);
                if (((Boolean) ((ArrayList) this.f).get(i)).booleanValue()) {
                    fn2 fn2Var = new fn2(R.drawable.mini_ephemeral_hidden_14, 0);
                    fn2Var.a(ave.u6);
                    fn2Var.n = 1;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                    spannableStringBuilder.append((CharSequence) " *");
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    qq0Var.a.setText(spannableStringBuilder);
                } else {
                    qq0Var.a.setText(str4);
                }
                qq0Var.b.setText((CharSequence) ((ArrayList) this.e).get(i));
                qq0Var.c = str4;
                break;
            case 1:
                sz0 sz0Var = (sz0) this.f;
                if (i != (sz0Var.I1 ? b() - 1 : 0)) {
                    ((qb9) this.d).t(rc9Var, i - (!sz0Var.I1 ? 1 : 0));
                    break;
                }
                break;
            case 2:
                i4g i4gVar = (i4g) rc9Var.a;
                i4gVar.d(1, false, false);
                i4gVar.setSize(((q22) this.f).N);
                i4gVar.e(((ArrayList) this.d).get(i), 1, 0, null);
                break;
            default:
                ArrayList arrayList = (ArrayList) this.d;
                x6f x6fVar = (x6f) arrayList.get(i);
                a7f a7fVar = (a7f) rc9Var.a;
                boolean z2 = i < arrayList.size() - 1;
                a7fVar.getClass();
                fyb fybVar = x6fVar.a;
                a7fVar.c = z2;
                b7f b7fVar = a7fVar.y;
                int i5 = b7fVar.a;
                TextPaint textPaint2 = b7fVar.r0;
                boolean z3 = b7fVar.c;
                boolean z4 = b7fVar.d;
                TextPaint textPaint3 = b7fVar.s0;
                long j = b7fVar.b;
                TextPaint textPaint4 = b7fVar.q0;
                wue wueVar = b7fVar.e;
                gg7 w1 = gg7.w1(i5);
                ?? r6 = a7fVar.a;
                r6.setAnimatedEmojiDrawable(null);
                r6.c();
                r6.setScaleX(1.0f);
                r6.setScaleY(1.0f);
                r6.setRoundRadius(0);
                int u0 = ave.u0(ave.s6, wueVar);
                r6.setColorFilter(null);
                ox9 ox9Var = x6fVar.b;
                if (ox9Var != null) {
                    String f = b7fVar.f(ox9Var.a);
                    z77 z77Var = ox9Var.d;
                    fac facVar2 = z77Var != null ? z77Var.k : null;
                    int i6 = (int) ox9Var.f;
                    a7fVar.n = false;
                    a7fVar.r = ox9Var.b;
                    nd0 nd0Var = new nd0((wue) null);
                    r6.setRoundRadius(pm.M(10.0f));
                    z = z4;
                    textPaint = textPaint2;
                    if (ox9Var.a == zhf.h(i5).e()) {
                        nd0Var.f(22);
                        nd0Var.p = 0.38f;
                        r6.setImageDrawable(nd0Var);
                    } else {
                        long j2 = ox9Var.a;
                        if (j2 == 2666000) {
                            nd0Var.f(21);
                            nd0Var.p = 0.38f;
                            r6.setImageDrawable(nd0Var);
                        } else {
                            TLObject b2 = j2 > 0 ? w1.b2(Long.valueOf(j2)) : w1.O0(Long.valueOf(-j2));
                            nd0Var.q(b2);
                            r6.g(b2, nd0Var);
                        }
                    }
                    facVar = facVar2;
                    i3 = i6;
                    i2 = u0;
                    str = f;
                } else {
                    z = z4;
                    textPaint = textPaint2;
                    if (fybVar == null) {
                        String M0 = rf6.M0(2131743397, null);
                        if (z) {
                            nd0 nd0Var2 = new nd0((wue) null);
                            nd0Var2.f(1);
                            nd0Var2.p = 0.38f;
                            r6.setRoundRadius(pm.M(10.0f));
                            r6.setImageDrawable(nd0Var2);
                            i2 = u0;
                        } else {
                            r6.setImageResource(R.drawable.other_chats);
                            i2 = u0;
                            r6.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        ArrayList arrayList2 = (ArrayList) w1.X.f(j);
                        facVar = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((z77) arrayList2.get(0)).k;
                        qub qubVar = (qub) w1.W.f(j);
                        int i7 = qubVar != null ? qubVar.unread_count : 0;
                        a7fVar.n = w1.t2(b7fVar.b, 0L, null);
                        a7fVar.r = false;
                        str = M0;
                        i3 = i7;
                    } else {
                        i2 = u0;
                        String str5 = fybVar.title;
                        fac facVar3 = fybVar.topMessage;
                        int i8 = fybVar.unread_count;
                        str = str5;
                        a7fVar.n = w1.t2(b7fVar.b, fybVar.id, null);
                        a7fVar.r = fybVar.pinned;
                        if (z3) {
                            long n = nth.n(fybVar.from_id);
                            TLObject b22 = n > 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
                            nd0 nd0Var3 = new nd0((wue) null);
                            nd0Var3.q(b22);
                            r6.setRoundRadius(pm.M(10.0f));
                            r6.g(b22, nd0Var3);
                            str = b22 instanceof s8d ? iif.r((s8d) b22) : b22 instanceof iqb ? ((iqb) b22).title : str;
                        } else if (fybVar.id == 1) {
                            r6.setImageResource(R.drawable.msg_filled_general);
                            r6.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        } else {
                            long j3 = fybVar.icon_emoji_id;
                            if (j3 != 0) {
                                r6.setAnimatedEmojiDrawable(en.m(zhf.w0, j3, null, 3));
                            } else {
                                r6.setImageDrawable(xq4.e(fybVar));
                            }
                        }
                        i3 = i8;
                        facVar = facVar3;
                    }
                }
                a7fVar.s = x6fVar.a() == b7fVar.O;
                a7fVar.h = i3 > 0 ? i3 > 999 ? "999+" : String.valueOf(i3) : null;
                int i9 = ave.A6;
                textPaint4.setColor(ave.u0(i9, wueVar));
                TextPaint textPaint5 = textPaint;
                textPaint5.setColor(i2);
                textPaint3.setColor(ave.q1(0.6f, ave.u0(i9, wueVar)));
                int M = b7fVar.M - pm.M(40.0f);
                CharSequence charSequence4 = "";
                String e1 = facVar != null ? rf6.e1(facVar.date) : "";
                int ceil = (int) Math.ceil(textPaint5.measureText(e1));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                a7fVar.f = new StaticLayout(e1, textPaint5, ceil, alignment, 1.0f, 0.0f, false);
                int M2 = ((((M - pm.M(26.0f)) - a7fVar.f.getWidth()) - pm.M(6.0f)) - (a7fVar.n ? pm.M(18.0f) : 0)) - (a7fVar.r ? pm.M(19.0f) : 0);
                String replace = str == null ? "" : str.toString().replace('\n', ' ');
                int i10 = (z3 || z) ? 0 : 1;
                HashMap hashMap = b7fVar.p0;
                if (facVar != null) {
                    long j4 = ((facVar.id << 1) ^ (facVar.dialog_id * 31)) ^ i10;
                    CharSequence charSequence5 = (CharSequence) hashMap.get(Long.valueOf(j4));
                    if (charSequence5 != null) {
                        charSequence4 = charSequence5;
                    } else {
                        z77 z77Var2 = new z77(i5, facVar, false, false);
                        CharSequence charSequence6 = z77Var2.z;
                        if (charSequence6 == null) {
                            charSequence6 = z77Var2.v;
                        }
                        if (charSequence6 == null) {
                            i4 = i10;
                        } else {
                            i4 = i10;
                            charSequence4 = charSequence6.toString().replace('\n', ' ');
                        }
                        if (i4 == 0 || z77Var2.k.out) {
                            charSequence2 = charSequence4;
                        } else {
                            charSequence2 = charSequence4;
                            long G1 = z77.G1(facVar.from_id);
                            if (G1 > 0) {
                                s8d b23 = gg7.w1(i5).b2(Long.valueOf(G1));
                                if (b23 != null) {
                                    str3 = iif.k(b23, true);
                                    if (!TextUtils.isEmpty(str3)) {
                                        charSequence3 = TextUtils.concat(str3, ": ", charSequence2);
                                        charSequence4 = wx3.m(charSequence3, textPaint3.getFontMetricsInt(), false, null, 0);
                                        hashMap.put(Long.valueOf(j4), charSequence4);
                                    }
                                }
                                str3 = null;
                                if (!TextUtils.isEmpty(str3)) {
                                }
                            } else {
                                if (G1 < 0 && G1 != j && (O0 = gg7.w1(i5).O0(Long.valueOf(-G1))) != null) {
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
                        charSequence4 = wx3.m(charSequence3, textPaint3.getFontMetricsInt(), false, null, 0);
                        hashMap.put(Long.valueOf(j4), charSequence4);
                    }
                }
                if (!TextUtils.isEmpty(b7fVar.P)) {
                    if (!b7fVar.m(x6fVar)) {
                        TLObject e = b7fVar.e(x6fVar);
                        String p = e instanceof s8d ? iif.p((s8d) e) : e instanceof iqb ? gd2.K(false, (iqb) e) : null;
                        if (p != null && p.toLowerCase().contains(b7fVar.P)) {
                            StringBuilder sb = new StringBuilder("@");
                            TLObject e2 = b7fVar.e(x6fVar);
                            sb.append(e2 instanceof s8d ? iif.p((s8d) e2) : e2 instanceof iqb ? gd2.K(false, (iqb) e2) : null);
                            SpannableStringBuilder y1 = pm.y1(sb.toString(), b7fVar.P, wueVar);
                            if (y1 != null) {
                                String str6 = replace;
                                charSequence = y1;
                                str2 = str6;
                                CharSequence m = wx3.m(str2, textPaint4.getFontMetricsInt(), false, null, 0);
                                float max = Math.max(0, M2);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                a7fVar.d = new StaticLayout(TextUtils.ellipsize(m, textPaint4, max, truncateAt), textPaint4, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
                                String str7 = a7fVar.h;
                                int measureText = M - (str7 == null ? ((int) b7fVar.t0.measureText(str7)) + pm.M(22.0f) : 0);
                                a7fVar.e = o3b.c(charSequence, textPaint3, Math.max(1, measureText), alignment, pm.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
                                if (a7fVar.n && a7fVar.w == null) {
                                    a7fVar.w = a7fVar.getContext().getDrawable(R.drawable.list_mute).mutate();
                                }
                                if (a7fVar.r && a7fVar.x == null) {
                                    a7fVar.x = a7fVar.getContext().getDrawable(R.drawable.list_pin).mutate();
                                }
                                a7fVar.requestLayout();
                                a7fVar.invalidate();
                                break;
                            }
                        }
                    } else {
                        ?? y12 = pm.y1(replace, b7fVar.P, wueVar);
                        if (y12 != null) {
                            replace = y12;
                        }
                    }
                }
                str2 = replace;
                charSequence = charSequence4;
                CharSequence m2 = wx3.m(str2, textPaint4.getFontMetricsInt(), false, null, 0);
                float max2 = Math.max(0, M2);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                a7fVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint4, max2, truncateAt2), textPaint4, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
                String str72 = a7fVar.h;
                int measureText2 = M - (str72 == null ? ((int) b7fVar.t0.measureText(str72)) + pm.M(22.0f) : 0);
                a7fVar.e = o3b.c(charSequence, textPaint3, Math.max(1, measureText2), alignment, pm.M(1.0f), truncateAt2, Math.max(1, measureText2), 2, true);
                if (a7fVar.n) {
                    a7fVar.w = a7fVar.getContext().getDrawable(R.drawable.list_mute).mutate();
                }
                if (a7fVar.r) {
                    a7fVar.x = a7fVar.getContext().getDrawable(R.drawable.list_pin).mutate();
                }
                a7fVar.requestLayout();
                a7fVar.invalidate();
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                Context context = viewGroup.getContext();
                qq0 qq0Var = new qq0(context);
                qq0Var.setOrientation(0);
                qq0Var.setPadding(pm.M(16.0f), pm.M(8.0f), pm.M(16.0f), pm.M(8.0f));
                ac acVar = new ac(context, (byte) 17);
                qq0Var.b = acVar;
                ws7.i(acVar);
                acVar.setTextSize(1, 16.0f);
                int i2 = ave.A6;
                bwe.X(acVar, i2, null);
                acVar.setTag(Integer.valueOf(i2));
                acVar.setMaxLines(2);
                acVar.setEllipsize(TextUtils.TruncateAt.END);
                qq0Var.addView(acVar, g2i.q(-1, -2, 1.0f, 16, 0, 0, pm.M(8.0f), 0));
                TextView textView = new TextView(context);
                qq0Var.a = textView;
                textView.setTextSize(1, 14.0f);
                int i3 = ave.s6;
                bwe.X(textView, i3, null);
                textView.setTag(Integer.valueOf(i3));
                qq0Var.addView(textView, g2i.p(-2, -2, 0.0f, 16));
                qq0Var.setLayoutParams(new dc9(-1, -2));
                return new bb9(qq0Var);
            case 1:
                return i == -1000 ? new bb9(new wb((sz0) this.f, (Context) this.e)) : ((qb9) this.d).x(viewGroup, i);
            case 2:
                p22 p22Var = new p22(this, (Context) this.e);
                p22Var.b = false;
                return new bb9(p22Var);
            default:
                a7f a7fVar = new a7f((b7f) this.f, viewGroup.getContext());
                a7fVar.setLayoutParams(new dc9(-1, -2));
                return new bb9(a7fVar);
        }
    }

    public rq0(sz0 sz0Var, qb9 qb9Var, Context context) {
        this.c = (byte) 1;
        this.f = sz0Var;
        this.d = qb9Var;
        this.e = context;
    }

    public rq0(b7f b7fVar) {
        this.c = (byte) 3;
        this.f = b7fVar;
        this.d = new ArrayList();
    }
}
