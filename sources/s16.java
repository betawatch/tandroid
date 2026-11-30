// default package

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s16 extends qa9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ s16(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                int i = ub9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (ub9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // xa9
    public final int b() {
        int i;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (z) {
                    ArrayList arrayList = languageSelectActivity.e;
                    if (arrayList != null) {
                        return arrayList.size();
                    }
                    return 0;
                }
                if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                    int i2 = languageSelectActivity.getMessagesController().N2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().M2() && !languageSelectActivity.getMessagesController().M3()) {
                        i2++;
                    }
                    if (languageSelectActivity.e0() || languageSelectActivity.f0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                vh9 vh9Var = (vh9) eVar;
                if (!z) {
                    return vh9Var.h.size() + (vh9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = vh9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // xa9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().N2()) {
                                int i4 = i - 2;
                                if (i3 == 0) {
                                    languageSelectActivity.manualTranslationPosition = i;
                                    break;
                                } else {
                                    i3 = i4;
                                }
                            } else {
                                languageSelectActivity.manualTranslationPosition = -1;
                            }
                            if (!languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().M3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.e0() || languageSelectActivity.f0()) {
                                languageSelectActivity.doNotTranslatePosition = i;
                                int i6 = i3 - 1;
                                if (i3 != 0) {
                                    i3 = i6;
                                }
                            }
                            i2 = i3 - 1;
                            if (i3 == 0) {
                                languageSelectActivity.n = i;
                                break;
                            }
                        }
                    } else {
                        i2 = i;
                    }
                    int i7 = i2 - 1;
                    if (i2 != 0) {
                        if (!languageSelectActivity.h.isEmpty()) {
                            if (i7 != languageSelectActivity.h.size()) {
                                if (i7 == languageSelectActivity.f.size() + languageSelectActivity.h.size() + 1) {
                                }
                            }
                        }
                        if (!languageSelectActivity.h.isEmpty() || i7 != languageSelectActivity.f.size()) {
                            languageSelectActivity.r = i - i7;
                        }
                    }
                }
                break;
            default:
                if (z || i != ((vh9) eVar).e) {
                    break;
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x02dd, code lost:
    
        if (r2 == (r0.e.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0331, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x032f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0301, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x032d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0184, code lost:
    
        if (r4 <= java.lang.Math.min((r8.x - hl.M(34.0f)) / 2.0f, (r8.x - hl.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        ud6 ud6Var;
        boolean z;
        int i2;
        int i3;
        String sb;
        boolean z2;
        int i4 = i;
        byte b = this.c;
        boolean z3 = this.e;
        CharSequence charSequence = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r8c r8cVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = ub9Var.f;
                View view = ub9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    spb spbVar = (spb) view;
                    spbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ud6Var = (ud6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = ls2.k(1, i4, languageSelectActivity.h);
                            }
                            ud6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ud6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ud6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ud6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ud6Var != null) {
                        boolean h = ud6Var.h();
                        String str = ud6Var.a;
                        if (h) {
                            spbVar.b(String.format("%1$s (%2$s)", str, xd6.M0(2131748797, null)), ud6Var.b, !z);
                        } else {
                            spbVar.b(str, ud6Var.b, !z);
                        }
                    }
                    spbVar.setChecked(ud6Var == xd6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        tob tobVar = (tob) view;
                        View view2 = tobVar.e;
                        TextView textView = tobVar.d;
                        TextView textView2 = tobVar.c;
                        boolean z4 = tobVar.I;
                        boolean z5 = xd6.a0;
                        if (z4 != z5) {
                            tobVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            tobVar.removeView(textView2);
                            boolean z6 = xd6.a0;
                            tobVar.addView(textView2, rwe.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : tobVar.F, 0.0f, z6 ? tobVar.F : 70.0f, 0.0f));
                            textView.setGravity(xd6.a0 ? 5 : 3);
                            tobVar.removeView(textView);
                            boolean z7 = xd6.a0;
                            tobVar.addView(textView, rwe.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : tobVar.F, 36.0f, z7 ? tobVar.F : 64.0f, 0.0f));
                            tobVar.removeView(view2);
                            tobVar.addView(view2, rwe.d(37, 20.0f, (xd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = xd6.M0(2131745046, null);
                                boolean e0 = languageSelectActivity.e0();
                                if (!languageSelectActivity.f0() && !languageSelectActivity.e0()) {
                                    r6 = false;
                                }
                                tobVar.f(M0, e0, r6);
                                tobVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            tobVar.f(xd6.M0(2131745047, null), languageSelectActivity.f0(), true);
                            tobVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((oh5) view).setText(xd6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743602 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        oqb oqbVar = (oqb) view;
                        oqbVar.d();
                        HashSet b0 = vh9.b0();
                        String M02 = xd6.M0(2131751315, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (b0.size() != 0) {
                                if (b0.size() != 1) {
                                    Iterator it = b0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String F0 = p7c.F0(p7c.K0(str2, zArr, null));
                                        if (F0 != null) {
                                            sb2.append(F0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = oqbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = hl.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = p7c.F0(p7c.K0((String) b0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(xd6.J0(b0.size(), "Languages"), Integer.valueOf(b0.size()));
                        }
                        oqbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((oqb) view).d();
                        break;
                    } else if (i5 == 6) {
                        fpb fpbVar = (fpb) view;
                        ve1 ve1Var = fpbVar.a;
                        boolean z8 = fpbVar.n;
                        boolean z9 = xd6.a0;
                        if (z8 != z9) {
                            fpbVar.n = z9;
                            ve1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ve1Var.getLayoutParams();
                            layoutParams.gravity = (xd6.a0 ? 5 : 3) | 48;
                            ve1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            fpbVar.setTopPadding(0);
                            fpbVar.setBottomPadding(16);
                            break;
                        } else {
                            fpbVar.setText(xd6.M0(2131743601, null));
                            fpbVar.setTopPadding(11);
                            fpbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                vh9 vh9Var = (vh9) eVar;
                int i6 = ub9Var.f;
                View view3 = ub9Var.a;
                if (i6 == 0) {
                    uob uobVar = (uob) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < vh9Var.f.size()) {
                            r8cVar = (r8c) vh9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = vh9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < vh9Var.h.size()) {
                            r8cVar = (r8c) vh9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (r8cVar != null) {
                        String str3 = r8cVar.c;
                        if (str3 == null) {
                            str3 = r8cVar.b;
                        }
                        uobVar.b(str3, r8cVar.b, false, !z2);
                        uobVar.setChecked(vh9Var.r.contains(r8cVar.a));
                        break;
                    }
                } else if (i6 == 1) {
                    break;
                }
                break;
        }
        return;
        charSequence = sb;
        if (charSequence == null) {
        }
        oqbVar.c(M02, charSequence, true, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new oqb(context) : i != 6 ? new kga(context, (jl9) null) : new fpb(context) : new oh5(context) : new tob(context);
                } else {
                    spb spbVar = new spb(context);
                    spbVar.e = 50;
                    spbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    spbVar.a = textView;
                    vsb.X(textView, xrb.G6, null);
                    tn8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((xd6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = xd6.a0;
                    spbVar.addView(textView, rwe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    spbVar.b = textView2;
                    vsb.X(textView2, xrb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(xd6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = xd6.a0;
                    spbVar.addView(textView2, rwe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    spbVar.c = radioButton;
                    radioButton.setSize(hl.M(20.0f));
                    vsb.O(radioButton, xrb.g7, xrb.h7, null);
                    spbVar.addView(radioButton, rwe.d(20, 20.0f, (xd6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    spbVar.h = xd6.a0;
                    spbVar.setClipChildren(false);
                    view = spbVar;
                }
                return new ba9(view);
            default:
                if (i == 0) {
                    view2 = new uob(context);
                } else if (i != 2) {
                    view2 = new kga(context, (jl9) null);
                } else {
                    oh5 oh5Var = new oh5(context);
                    oh5Var.setText(xd6.M0(2131752081, null));
                    view2 = oh5Var;
                }
                return new ba9(view2);
        }
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                View view = ub9Var.a;
                if (view instanceof spb) {
                    ((spb) view).c();
                    break;
                }
                break;
        }
    }
}
