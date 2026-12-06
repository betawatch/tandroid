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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bs extends ie9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(qd2 qd2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        i97 i97Var;
        if (qd2Var != null) {
            xd2 xd2Var = qd2Var.xb;
            k97 messageObject = qd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    qd2Var.T2(true);
                    gs9 gs9Var = messageObject.y2;
                    ArrayList arrayList2 = gs9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) gs9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((dub) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((dub) arrayList2.get(size)).getY() + qd2Var.t0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (i97Var = qd2Var.o3) == null) {
                        qd2Var.T2(true);
                        int i2 = qd2Var.t0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = qd2Var.u1 ? to9.w(10.0f, qd2Var.V1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) qd2Var.v3;
                        charSequence = messageObject.z;
                        arrayList = i97Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            h97 h97Var = (h97) arrayList.get(i3);
                            StaticLayout staticLayout = h97Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = h97Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (h97Var.r(arrayList, xd2Var) + h97Var.f + h97Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - h97Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + h97Var.r(arrayList, xd2Var) + w + h97Var.f;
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

    @Override // ie9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gs) obj).g3.size();
            case 1:
                return ((nc0) obj).g3.size() + 1;
            case 2:
                return ((p91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                m97 m97Var = ((ga7) obj).r;
                if (m97Var == null) {
                    return 0;
                }
                return m97Var.f.size();
            default:
                return ((va8) obj).f.size();
        }
    }

    @Override // ie9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((nc0) obj).g3.size()) {
                    return 1L;
                }
                return ((mc0) r3.get(i)).a;
            case 2:
                p91 p91Var = (p91) obj;
                return ((p91Var.J - (i / 12)) * 100) + (p91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // ie9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((nc0) this.d).g3.size() ? 1 : 0;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], mwb, nvb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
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
                fs fsVar = (fs) ef9Var.a;
                s66 s66Var = (s66) ((gs) obj).g3.get(i);
                int i5 = fs.h;
                es esVar = fsVar.c;
                int i6 = s66Var.b;
                int i7 = s66Var.d;
                esVar.setImageResource(i6);
                TextView textView = fsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!s66Var.e || uic.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(fg6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(fg6.M0(i7, null)));
                    ro2 ro2Var = new ro2(R.drawable.msg_mini_premiumlock, 0);
                    ro2Var.n = 1;
                    ro2Var.c(ul.M(13.0f));
                    spannableString.setSpan(ro2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = ul.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                fsVar.b(m0f.a(s66Var), false);
                int M = ul.M(18.0f);
                int i8 = svb.i6;
                qwb.R(esVar, svb.i0(M, M, M, M, 0, svb.x0(r12, i8, false), -16777216), r12, qwb.M(i8), r12);
                esVar.setForeground(s66Var.c);
                break;
            case 1:
                nc0 nc0Var = (nc0) obj;
                rc0 rc0Var = nc0Var.l3;
                ArrayList arrayList = nc0Var.g3;
                oc0 oc0Var = (oc0) ef9Var.a;
                if (ef9Var.f != 0) {
                    oc0Var.d = true;
                    i2 = ((e) rc0Var).currentAccount;
                    boolean z3 = !uic.h(i2).p();
                    if (oc0Var.w != z3) {
                        oc0Var.w = z3;
                        oc0Var.invalidate();
                    }
                    oc0Var.a = nc0Var.k3;
                    z = nc0Var.i3 == 1;
                    if (oc0Var.c != z) {
                        oc0Var.c = z;
                        oc0Var.invalidate();
                        break;
                    }
                } else {
                    oc0Var.d = false;
                    mc0 mc0Var = (mc0) arrayList.get(i);
                    if (mc0Var.b) {
                        i3 = ((e) rc0Var).currentAccount;
                        if (!uic.h(i3).p()) {
                            z2 = true;
                            if (oc0Var.w != z2) {
                                oc0Var.w = z2;
                                oc0Var.invalidate();
                            }
                            oc0Var.a = mc0Var;
                            z = nc0Var.i3 == ((mc0) arrayList.get(i)).a;
                            if (oc0Var.c == z) {
                                oc0Var.c = z;
                                oc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (oc0Var.w != z2) {
                    }
                    oc0Var.a = mc0Var;
                    if (nc0Var.i3 == ((mc0) arrayList.get(i)).a) {
                    }
                    if (oc0Var.c == z) {
                    }
                }
                break;
            case 2:
                m91 m91Var = (m91) ef9Var.a;
                p91 p91Var = (p91) obj;
                int i9 = p91Var.J - (i / 12);
                int i10 = p91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = m91Var.b;
                SparseArray sparseArray2 = (SparseArray) p91Var.T.get((i9 * 100) + i10);
                p91 p91Var2 = m91Var.y;
                boolean z4 = (i9 == m91Var.b && i10 == m91Var.c) ? false : true;
                m91Var.b = i9;
                m91Var.c = i10;
                m91Var.n = sparseArray2;
                if (z4 && m91Var.r != null) {
                    for (int i12 = 0; i12 < m91Var.r.size(); i12++) {
                        ((ImageReceiver) m91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) m91Var.r.valueAt(i12)).p0(null);
                    }
                    m91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (m91Var.r == null) {
                        m91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (m91Var.r.get(keyAt, r4) == null && ((n91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(m91Var);
                            k97 k97Var = ((n91) sparseArray2.get(keyAt)).a;
                            if (k97Var != null) {
                                boolean u2 = k97Var.u2();
                                if (k97.L4(k97Var.k)) {
                                    TLRPC.Document F0 = k97Var.F0();
                                    TLRPC.PhotoSize x = df4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = df4.x(F0.thumbs, yt7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (k97Var.I1 != null) {
                                            imageReceiver.d0(sr5.c(x2, F0), u2 ? "5_5_b" : "44_44", k97Var.I1, null, k97Var, 0);
                                        } else {
                                            imageReceiver.b0(sr5.c(x2, F0), u2 ? "5_5_b" : "44_44", sr5.c(x, F0), "b", null, k97Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = k97Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !k97Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = df4.x(k97Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = df4.x(k97Var.p0, yt7.q5, false, x3, false);
                                        if (!k97Var.z0) {
                                            i4 = ((e) p91Var2).currentAccount;
                                            if (!ss3.q(i4).d(k97Var)) {
                                                BitmapDrawable bitmapDrawable2 = k97Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, k97Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, sr5.f(x3, k97Var.n0), "b", null, k97Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = k97Var.I1;
                                        TLObject tLObject = k97Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            sr5 f = sr5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = k97Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, k97Var, k97.S5(k97Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(sr5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", sr5.f(x3, k97Var.n0), "b", null, x4 != null ? x4.size : 0L, null, k97Var, k97.S5(k97Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(ul.M(22.0f));
                                m91Var.r.put(keyAt, imageReceiver);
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
                m91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                m91Var.e = (calendar.get(7) + 6) % 7;
                m91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = m91Var.d + m91Var.e;
                m91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                m91Var.a.l(fg6.e0(calendar.getTimeInMillis() / 1000, true), false);
                p91Var2.B0(m91Var, false);
                m91Var.c(p91Var.Q, p91Var.R);
                m91Var.b(1.0f);
                p91Var.B0(m91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                ga7 ga7Var = (ga7) obj;
                xu xuVar = ga7Var.f;
                int i16 = ga7Var.a;
                m97 m97Var = ga7Var.r;
                if (m97Var != null && ef9Var.f == 0) {
                    qd2 qd2Var = (qd2) ef9Var.a;
                    qd2Var.setInvalidateSpoilersParent(m97Var.i);
                    qd2Var.y3(xuVar.getMeasuredWidth(), xuVar.getMeasuredHeight());
                    int f1 = qd2Var.getMessageObject() != null ? qd2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        ga7Var.d0.d.b((k97) ga7Var.r.f.get(i));
                    }
                    k97 k97Var2 = (k97) ga7Var.r.f.get(i);
                    m97 m97Var2 = ga7Var.r;
                    qd2Var.w3(k97Var2, (f97) m97Var2.d.get(((k97) m97Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        qd2Var.setDelegate(new ll2((byte) 22));
                    }
                    if (ga7Var.r.f.size() > 1) {
                        qd2Var.j3(i16 == 1, false);
                        boolean z5 = f1 == ((k97) ga7Var.r.f.get(i)).f1();
                        m97 m97Var3 = ga7Var.r;
                        boolean z6 = m97Var3.g.get(((k97) m97Var3.f.get(i)).f1(), false);
                        qd2Var.l3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) ef9Var.a;
                va8 va8Var = (va8) obj;
                textView2.setText((CharSequence) va8Var.f.get(i));
                textView2.setTextColor(i == va8Var.d ? va8Var.F : va8Var.E);
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                fs fsVar = new fs(context);
                Paint paint = new Paint(1);
                fsVar.a = paint;
                Paint paint2 = new Paint(1);
                fsVar.b = paint2;
                fsVar.setOrientation(1);
                fsVar.setWillNotDraw(false);
                es esVar = new es(context);
                fsVar.c = esVar;
                esVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
                fsVar.addView(esVar, n0f.r(58, 58, 1));
                TextView textView = new TextView(context);
                fsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(svb.x0(null, svb.G6, false));
                fsVar.addView(textView, n0f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, ul.M(0.5f)));
                paint2.setColor(-1);
                return new md9(fsVar);
            case 1:
                nc0 nc0Var = (nc0) obj;
                return new md9(new oc0(nc0Var.l3, nc0Var.getContext()));
            case 2:
                return new md9(new m91((p91) obj, viewGroup.getContext()));
            case 3:
                return new md9(((u72) obj).M);
            case 4:
                return new md9(new vb((byte) 7, ((p92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ga7 ga7Var = (ga7) obj;
                ma7 ma7Var = ga7Var.d0;
                ea7 ea7Var = new ea7(this, context2, ma7Var.x, ga7Var.K, ma7Var.G);
                ea7Var.setClipChildren(false);
                ea7Var.setClipToPadding(false);
                ea7Var.setDelegate(new fa7(this));
                return new md9(ea7Var);
            default:
                db6 db6Var = new db6(viewGroup.getContext(), null);
                db6Var.setGravity(17);
                db6Var.setTypeface(ul.o());
                db6Var.setTextSize(1, 14.0f);
                db6Var.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                db6Var.setEllipsize(TextUtils.TruncateAt.END);
                db6Var.setSingleLine();
                db6Var.setMaxLines(1);
                db6Var.setLayoutParams(new qe9(-2, ul.M(28.0f)));
                b7f.b(db6Var, 0.075f, 1.4f);
                return new md9(db6Var);
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                ga7 ga7Var = (ga7) this.d;
                aa7 aa7Var = ga7Var.e;
                ma7 ma7Var = ga7Var.d0;
                if (ga7Var.r != null && (i = ga7Var.a) != 1) {
                    View view = ef9Var.a;
                    if (view instanceof qd2) {
                        qd2 qd2Var = (qd2) view;
                        if (i != 0) {
                            qd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            f97 c = ga7Var.c(qd2Var.getMessageObject());
                            qd2Var.setDrawSelectionBackground(c == null);
                            qd2Var.l3(true, c == null, false);
                            o97 o97Var = ma7Var.d;
                            if (!o97Var.i && o97Var.d != null && ga7Var.d(qd2Var)) {
                                k97 messageObject = qd2Var.getMessageObject();
                                o97 o97Var2 = ma7Var.d;
                                vv1 vv1Var = o97Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = o97Var2.e) < 0 || o97Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    int[] f = str == null ? null : ks9.f(messageObject, str, vv1Var.o);
                                    o97 o97Var3 = ma7Var.d;
                                    if (f != null) {
                                        o97Var3.e = f[0];
                                        o97Var3.f = f[1];
                                    } else {
                                        o97Var3.e = 0;
                                        o97Var3.f = Math.min(qh7.s1(ma7Var.x).n4.Y1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            o97 o97Var4 = ma7Var.d;
                            if (!o97Var4.i && o97Var4.d != null && o97Var4.e >= 0 && ga7Var.d(qd2Var) && !aa7Var.w()) {
                                o97 o97Var5 = ma7Var.d;
                                aa7Var.Z(qd2Var, o97Var5.e, o97Var5.f);
                                if (ga7Var.c0) {
                                    ga7Var.M = D(qd2Var, ma7Var.d.e, false);
                                    ga7Var.N = D(qd2Var, ma7Var.d.f, true);
                                    ga7Var.O = true;
                                    ga7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(ef9 ef9Var, int i) {
    }

    private final void F(ef9 ef9Var, int i) {
    }
}
