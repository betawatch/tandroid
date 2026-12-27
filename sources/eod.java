// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tod b;

    public /* synthetic */ eod(tod todVar, byte b) {
        this.a = b;
        this.b = todVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        tod todVar = this.b;
        switch (b) {
            case 0:
                if (todVar.N && todVar.E != null) {
                    if (todVar.Z && todVar.W == null) {
                        l = an.M(8.0f);
                    } else if (todVar.W != null) {
                        l = todVar.l() >> 1;
                    }
                    if (!todVar.Z && !todVar.j0) {
                        boolean z = todVar.O;
                        ood oodVar = todVar.W;
                        if (z) {
                            if (oodVar.getBottom() - l < todVar.F.getMeasuredHeight() - todVar.n()) {
                                i = todVar.W.getBottom() - todVar.F.getMeasuredHeight();
                                o = todVar.n();
                                l = i + o;
                            }
                        } else if (oodVar.getTop() + l > todVar.o()) {
                            i = -todVar.W.getTop();
                            o = todVar.o();
                            l = i + o;
                        }
                    }
                    pn9 pn9Var = todVar.E;
                    if (pn9Var != null) {
                        if (!todVar.O) {
                            l = -l;
                        }
                        pn9Var.scrollBy(0, l);
                    }
                    an.h3(this);
                    break;
                }
                break;
            case 1:
                tod todVar2 = this.b;
                ptb ptbVar = todVar2.m0;
                Rect rect = todVar2.B;
                kn2 kn2Var = todVar2.a0;
                ood oodVar2 = todVar2.X;
                if (oodVar2 != null && todVar2.C != null) {
                    ood oodVar3 = todVar2.W;
                    CharSequence r = todVar2.r(oodVar2, true);
                    pn9 pn9Var2 = todVar2.E;
                    if (pn9Var2 != null) {
                        pn9Var2.P0(false);
                    }
                    int i2 = todVar2.s;
                    int i3 = todVar2.t;
                    if (!rect.isEmpty()) {
                        int i4 = rect.right;
                        if (i2 > i4) {
                            i2 = i4 - 1;
                        }
                        int i5 = rect.left;
                        if (i2 < i5) {
                            i2 = i5 + 1;
                        }
                        int i6 = rect.top;
                        if (i3 < i6) {
                            i3 = i6 + 1;
                        }
                        int i7 = rect.bottom;
                        if (i3 > i7) {
                            i3 = i7 - 1;
                        }
                    }
                    int j = todVar2.j(i2, i3, todVar2.c, todVar2.d, oodVar2, true);
                    if (j >= r.length()) {
                        todVar2.h(j, kn2Var, true);
                        Layout layout = (Layout) kn2Var.d;
                        if (layout == null) {
                            todVar2.v = -1;
                            todVar2.u = -1;
                            break;
                        } else {
                            int lineCount = layout.getLineCount() - 1;
                            float f = i2 - todVar2.c;
                            if (f < ((Layout) kn2Var.d).getLineRight(lineCount) + an.M(4.0f) && f > ((Layout) kn2Var.d).getLineLeft(lineCount)) {
                                j = r.length() - 1;
                            }
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = todVar2.c;
                        int i9 = todVar2.d;
                        todVar2.e(false);
                        todVar2.C.setVisibility(0);
                        todVar2.K(oodVar2, oodVar3);
                        todVar2.u = j;
                        todVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            l24[] l24VarArr = (l24[]) spanned.getSpans(0, r.length(), l24.class);
                            int length = l24VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    l24 l24Var = l24VarArr[i10];
                                    int spanStart = spanned.getSpanStart(l24Var);
                                    int spanEnd = spanned.getSpanEnd(l24Var);
                                    if (j < spanStart || j > spanEnd) {
                                        i10++;
                                    } else {
                                        todVar2.u = spanStart;
                                        todVar2.v = spanEnd;
                                    }
                                } else {
                                    ao[] aoVarArr = (ao[]) spanned.getSpans(0, r.length(), ao.class);
                                    int length2 = aoVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            ao aoVar = aoVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(aoVar);
                                            int spanEnd2 = spanned.getSpanEnd(aoVar);
                                            if (j < spanStart2 || j > spanEnd2) {
                                                i11++;
                                            } else {
                                                todVar2.u = spanStart2;
                                                todVar2.v = spanEnd2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (todVar2.u == todVar2.v) {
                            while (true) {
                                int i12 = todVar2.u;
                                if (i12 > 0 && tod.x(r.charAt(i12 - 1))) {
                                    todVar2.u--;
                                }
                            }
                            while (todVar2.v < r.length() && tod.x(r.charAt(todVar2.v))) {
                                todVar2.v++;
                            }
                        }
                        todVar2.a = i8;
                        todVar2.b = i9;
                        todVar2.W = oodVar2;
                        try {
                            todVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        an.r(ptbVar);
                        an.h3(ptbVar);
                        todVar2.S();
                        todVar2.v();
                        if (oodVar3 != null) {
                            oodVar3.invalidate();
                        }
                        r7h r7hVar = todVar2.D;
                        if (r7hVar != null) {
                            r7hVar.a(true);
                        }
                        todVar2.i = true;
                        todVar2.R = true;
                        todVar2.k = true;
                        todVar2.g = 0.0f;
                        todVar2.f = 0.0f;
                        todVar2.E();
                    }
                    todVar2.z = false;
                    todVar2.e = false;
                    break;
                }
                break;
            default:
                qt4 qt4Var = todVar.Y;
                if (qt4Var != null && !todVar.P) {
                    qt4Var.hide(Long.MAX_VALUE);
                    an.i3(todVar.n0, 1000L);
                    break;
                }
                break;
        }
    }
}
