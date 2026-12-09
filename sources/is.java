// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class is extends mf9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(vd2 vd2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        na7 na7Var;
        if (vd2Var != null) {
            ce2 ce2Var = vd2Var.xb;
            pa7 messageObject = vd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    vd2Var.T2(true);
                    bt9 bt9Var = messageObject.y2;
                    ArrayList arrayList2 = bt9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) bt9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((zub) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((zub) arrayList2.get(size)).getY() + vd2Var.t0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (na7Var = vd2Var.o3) == null) {
                        vd2Var.T2(true);
                        int i2 = vd2Var.t0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = vd2Var.u1 ? op9.w(10.0f, vd2Var.V1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) vd2Var.v3;
                        charSequence = messageObject.z;
                        arrayList = na7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ma7 ma7Var = (ma7) arrayList.get(i3);
                            StaticLayout staticLayout = ma7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = ma7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (ma7Var.r(arrayList, ce2Var) + ma7Var.f + ma7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ma7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + ma7Var.r(arrayList, ce2Var) + w + ma7Var.f;
                                }
                                return (int) lineBottom;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // mf9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ns) obj).g3.size();
            case 1:
                return ((sc0) obj).g3.size() + 1;
            case 2:
                return ((v91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                ra7 ra7Var = ((lb7) obj).r;
                if (ra7Var == null) {
                    return 0;
                }
                return ra7Var.f.size();
            default:
                return ((ac8) obj).f.size();
        }
    }

    @Override // mf9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((sc0) obj).g3.size()) {
                    return 1L;
                }
                return ((rc0) r3.get(i)).a;
            case 2:
                v91 v91Var = (v91) obj;
                return ((v91Var.J - (i / 12)) * 100) + (v91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // mf9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((sc0) this.d).g3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0377  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], hxb, iwb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        BitmapDrawable bitmapDrawable;
        int i4;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ms msVar = (ms) ig9Var.a;
                z76 z76Var = (z76) ((ns) obj).g3.get(i);
                int i5 = ms.h;
                ls lsVar = msVar.c;
                int i6 = z76Var.b;
                int i7 = z76Var.d;
                lsVar.setImageResource(i6);
                TextView textView = msVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!z76Var.e || njc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(kh6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(kh6.M0(i7, null)));
                    wo2 wo2Var = new wo2(R.drawable.msg_mini_premiumlock, 0);
                    wo2Var.n = 1;
                    wo2Var.c(bm.M(13.0f));
                    spannableString.setSpan(wo2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = bm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                msVar.b(h1f.a(z76Var), false);
                int M = bm.M(18.0f);
                int i8 = nwb.i6;
                lxb.R(lsVar, nwb.i0(M, M, M, M, 0, nwb.x0(r12, i8, false), -16777216), r12, lxb.M(i8), r12);
                lsVar.setForeground(z76Var.c);
                break;
            case 1:
                sc0 sc0Var = (sc0) obj;
                wc0 wc0Var = sc0Var.l3;
                ArrayList arrayList = sc0Var.g3;
                tc0 tc0Var = (tc0) ig9Var.a;
                if (ig9Var.f != 0) {
                    tc0Var.d = true;
                    i2 = ((e) wc0Var).currentAccount;
                    boolean z3 = !njc.h(i2).p();
                    if (tc0Var.w != z3) {
                        tc0Var.w = z3;
                        tc0Var.invalidate();
                    }
                    tc0Var.a = sc0Var.k3;
                    z = sc0Var.i3 == 1;
                    if (tc0Var.c != z) {
                        tc0Var.c = z;
                        tc0Var.invalidate();
                        break;
                    }
                } else {
                    tc0Var.d = false;
                    rc0 rc0Var = (rc0) arrayList.get(i);
                    if (rc0Var.b) {
                        i3 = ((e) wc0Var).currentAccount;
                        if (!njc.h(i3).p()) {
                            z2 = true;
                            if (tc0Var.w != z2) {
                                tc0Var.w = z2;
                                tc0Var.invalidate();
                            }
                            tc0Var.a = rc0Var;
                            z = sc0Var.i3 == ((rc0) arrayList.get(i)).a;
                            if (tc0Var.c == z) {
                                tc0Var.c = z;
                                tc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (tc0Var.w != z2) {
                    }
                    tc0Var.a = rc0Var;
                    if (sc0Var.i3 == ((rc0) arrayList.get(i)).a) {
                    }
                    if (tc0Var.c == z) {
                    }
                }
                break;
            case 2:
                s91 s91Var = (s91) ig9Var.a;
                v91 v91Var = (v91) obj;
                int i9 = v91Var.J - (i / 12);
                int i10 = v91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = s91Var.b;
                SparseArray sparseArray2 = (SparseArray) v91Var.T.get((i9 * 100) + i10);
                v91 v91Var2 = s91Var.y;
                boolean z4 = (i9 == s91Var.b && i10 == s91Var.c) ? false : true;
                s91Var.b = i9;
                s91Var.c = i10;
                s91Var.n = sparseArray2;
                if (z4 && s91Var.r != null) {
                    for (int i12 = 0; i12 < s91Var.r.size(); i12++) {
                        ((ImageReceiver) s91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) s91Var.r.valueAt(i12)).p0(null);
                    }
                    s91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (s91Var.r == null) {
                        s91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (s91Var.r.get(keyAt, r4) == null && ((t91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(s91Var);
                            pa7 pa7Var = ((t91) sparseArray2.get(keyAt)).a;
                            if (pa7Var != null) {
                                boolean u2 = pa7Var.u2();
                                if (pa7.L4(pa7Var.k)) {
                                    TLRPC.Document F0 = pa7Var.F0();
                                    TLRPC.PhotoSize x = hf4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = hf4.x(F0.thumbs, dv7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (pa7Var.I1 != null) {
                                            imageReceiver.d0(ws5.c(x2, F0), u2 ? "5_5_b" : "44_44", pa7Var.I1, null, pa7Var, 0);
                                        } else {
                                            imageReceiver.b0(ws5.c(x2, F0), u2 ? "5_5_b" : "44_44", ws5.c(x, F0), "b", null, pa7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = pa7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !pa7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = hf4.x(pa7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = hf4.x(pa7Var.p0, dv7.q5, false, x3, false);
                                        if (!pa7Var.z0) {
                                            i4 = ((e) v91Var2).currentAccount;
                                            if (!ws3.q(i4).d(pa7Var)) {
                                                BitmapDrawable bitmapDrawable2 = pa7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, pa7Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, ws5.f(x3, pa7Var.n0), "b", null, pa7Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = pa7Var.I1;
                                        TLObject tLObject = pa7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            ws5 f = ws5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = pa7Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, pa7Var, pa7.S5(pa7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(ws5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", ws5.f(x3, pa7Var.n0), "b", null, x4 != null ? x4.size : 0L, null, pa7Var, pa7.S5(pa7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(bm.M(22.0f));
                                s91Var.r.put(keyAt, imageReceiver);
                                i13++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i13++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i14 = i10 + 1;
                s91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                s91Var.e = (calendar.get(7) + 6) % 7;
                s91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = s91Var.d + s91Var.e;
                s91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                s91Var.a.l(kh6.e0(calendar.getTimeInMillis() / 1000, true), false);
                v91Var2.B0(s91Var, false);
                s91Var.c(v91Var.Q, v91Var.R);
                s91Var.b(1.0f);
                v91Var.B0(s91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                lb7 lb7Var = (lb7) obj;
                cv cvVar = lb7Var.f;
                int i16 = lb7Var.a;
                ra7 ra7Var = lb7Var.r;
                if (ra7Var != null && ig9Var.f == 0) {
                    vd2 vd2Var = (vd2) ig9Var.a;
                    vd2Var.setInvalidateSpoilersParent(ra7Var.i);
                    vd2Var.y3(cvVar.getMeasuredWidth(), cvVar.getMeasuredHeight());
                    int f1 = vd2Var.getMessageObject() != null ? vd2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        lb7Var.d0.d.b((pa7) lb7Var.r.f.get(i));
                    }
                    pa7 pa7Var2 = (pa7) lb7Var.r.f.get(i);
                    ra7 ra7Var2 = lb7Var.r;
                    vd2Var.w3(pa7Var2, (ka7) ra7Var2.d.get(((pa7) ra7Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        vd2Var.setDelegate(new pl2((byte) 22));
                    }
                    if (lb7Var.r.f.size() > 1) {
                        vd2Var.j3(i16 == 1, false);
                        boolean z5 = f1 == ((pa7) lb7Var.r.f.get(i)).f1();
                        ra7 ra7Var3 = lb7Var.r;
                        boolean z6 = ra7Var3.g.get(((pa7) ra7Var3.f.get(i)).f1(), false);
                        vd2Var.l3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) ig9Var.a;
                ac8 ac8Var = (ac8) obj;
                textView2.setText((CharSequence) ac8Var.f.get(i));
                textView2.setTextColor(i == ac8Var.d ? ac8Var.F : ac8Var.E);
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ms msVar = new ms(context);
                Paint paint = new Paint(1);
                msVar.a = paint;
                Paint paint2 = new Paint(1);
                msVar.b = paint2;
                msVar.setOrientation(1);
                msVar.setWillNotDraw(false);
                ls lsVar = new ls(context);
                msVar.c = lsVar;
                lsVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                msVar.addView(lsVar, k1f.r(58, 58, 1));
                TextView textView = new TextView(context);
                msVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(nwb.x0(null, nwb.G6, false));
                msVar.addView(textView, k1f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new re9(msVar);
            case 1:
                sc0 sc0Var = (sc0) obj;
                return new re9(new tc0(sc0Var.l3, sc0Var.getContext()));
            case 2:
                return new re9(new s91((v91) obj, viewGroup.getContext()));
            case 3:
                return new re9(((y72) obj).M);
            case 4:
                return new re9(new wb((byte) 7, ((t92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                lb7 lb7Var = (lb7) obj;
                rb7 rb7Var = lb7Var.d0;
                jb7 jb7Var = new jb7(this, context2, rb7Var.x, lb7Var.K, rb7Var.G);
                jb7Var.setClipChildren(false);
                jb7Var.setClipToPadding(false);
                jb7Var.setDelegate(new kb7(this));
                return new re9(jb7Var);
            default:
                ic6 ic6Var = new ic6(viewGroup.getContext(), null);
                ic6Var.setGravity(17);
                ic6Var.setTypeface(bm.o());
                ic6Var.setTextSize(1, 14.0f);
                ic6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                ic6Var.setEllipsize(TextUtils.TruncateAt.END);
                ic6Var.setSingleLine();
                ic6Var.setMaxLines(1);
                ic6Var.setLayoutParams(new uf9(-2, bm.M(28.0f)));
                w7f.b(ic6Var, 0.075f, 1.4f);
                return new re9(ic6Var);
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                lb7 lb7Var = (lb7) this.d;
                fb7 fb7Var = lb7Var.e;
                rb7 rb7Var = lb7Var.d0;
                if (lb7Var.r != null && (i = lb7Var.a) != 1) {
                    View view = ig9Var.a;
                    if (view instanceof vd2) {
                        vd2 vd2Var = (vd2) view;
                        if (i != 0) {
                            vd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            ka7 c = lb7Var.c(vd2Var.getMessageObject());
                            vd2Var.setDrawSelectionBackground(c == null);
                            vd2Var.l3(true, c == null, false);
                            ta7 ta7Var = rb7Var.d;
                            if (!ta7Var.i && ta7Var.d != null && lb7Var.d(vd2Var)) {
                                pa7 messageObject = vd2Var.getMessageObject();
                                ta7 ta7Var2 = rb7Var.d;
                                zv1 zv1Var = ta7Var2.d;
                                if (zv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = ta7Var2.e) < 0 || ta7Var2.f <= i2)) {
                                    String str = zv1Var.i;
                                    int[] f = str == null ? null : ft9.f(messageObject, str, zv1Var.o);
                                    ta7 ta7Var3 = rb7Var.d;
                                    if (f != null) {
                                        ta7Var3.e = f[0];
                                        ta7Var3.f = f[1];
                                    } else {
                                        ta7Var3.e = 0;
                                        ta7Var3.f = Math.min(xi7.s1(rb7Var.x).n4.Y1.f(), zv1.d(messageObject));
                                    }
                                }
                            }
                            ta7 ta7Var4 = rb7Var.d;
                            if (!ta7Var4.i && ta7Var4.d != null && ta7Var4.e >= 0 && lb7Var.d(vd2Var) && !fb7Var.w()) {
                                ta7 ta7Var5 = rb7Var.d;
                                fb7Var.Z(vd2Var, ta7Var5.e, ta7Var5.f);
                                if (lb7Var.c0) {
                                    lb7Var.M = D(vd2Var, rb7Var.d.e, false);
                                    lb7Var.N = D(vd2Var, rb7Var.d.f, true);
                                    lb7Var.O = true;
                                    lb7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(ig9 ig9Var, int i) {
    }

    private final void F(ig9 ig9Var, int i) {
    }
}
