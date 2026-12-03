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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j36 extends kc9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ j36(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        switch (this.c) {
            case 0:
                int i = od9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (od9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // rc9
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
                if (languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().L2()) {
                    int i2 = languageSelectActivity.getMessagesController().M2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().L2() && !languageSelectActivity.getMessagesController().L3()) {
                        i2++;
                    }
                    if (languageSelectActivity.f0() || languageSelectActivity.g0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                oj9 oj9Var = (oj9) eVar;
                if (!z) {
                    return oj9Var.h.size() + (oj9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = oj9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // rc9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().L2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().M2()) {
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
                            if (!languageSelectActivity.getMessagesController().L2() || languageSelectActivity.getMessagesController().L3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.f0() || languageSelectActivity.g0()) {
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
                if (z || i != ((oj9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - ol.M(34.0f)) / 2.0f, (r8.x - ol.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        lf6 lf6Var;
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
        rac racVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = od9Var.f;
                View view = od9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    srb srbVar = (srb) view;
                    srbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            lf6Var = (lf6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = wt2.k(1, i4, languageSelectActivity.h);
                            }
                            lf6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (lf6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        lf6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (lf6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (lf6Var != null) {
                        boolean h = lf6Var.h();
                        String str = lf6Var.a;
                        if (h) {
                            srbVar.b(String.format("%1$s (%2$s)", str, of6.M0(2131748797, null)), lf6Var.b, !z);
                        } else {
                            srbVar.b(str, lf6Var.b, !z);
                        }
                    }
                    srbVar.setChecked(lf6Var == of6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        tqb tqbVar = (tqb) view;
                        View view2 = tqbVar.e;
                        TextView textView = tqbVar.d;
                        TextView textView2 = tqbVar.c;
                        boolean z4 = tqbVar.I;
                        boolean z5 = of6.a0;
                        if (z4 != z5) {
                            tqbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            tqbVar.removeView(textView2);
                            boolean z6 = of6.a0;
                            tqbVar.addView(textView2, sye.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : tqbVar.F, 0.0f, z6 ? tqbVar.F : 70.0f, 0.0f));
                            textView.setGravity(of6.a0 ? 5 : 3);
                            tqbVar.removeView(textView);
                            boolean z7 = of6.a0;
                            tqbVar.addView(textView, sye.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : tqbVar.F, 36.0f, z7 ? tqbVar.F : 64.0f, 0.0f));
                            tqbVar.removeView(view2);
                            tqbVar.addView(view2, sye.d(37, 20.0f, (of6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = of6.M0(2131745041, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                tqbVar.f(M0, f0, r6);
                                tqbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            tqbVar.f(of6.M0(2131745042, null), languageSelectActivity.g0(), true);
                            tqbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((fj5) view).setText(of6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().L2())) ? 2131743596 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        nsb nsbVar = (nsb) view;
                        nsbVar.d();
                        HashSet c0 = oj9.c0();
                        String M02 = of6.M0(2131751315, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (c0.size() != 0) {
                                if (c0.size() != 1) {
                                    Iterator it = c0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String z0 = o9c.z0(o9c.E0(str2, zArr, null));
                                        if (z0 != null) {
                                            sb2.append(z0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = nsbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = ol.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = o9c.z0(o9c.E0((String) c0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(of6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        nsbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((nsb) view).d();
                        break;
                    } else if (i5 == 6) {
                        frb frbVar = (frb) view;
                        uf1 uf1Var = frbVar.a;
                        boolean z8 = frbVar.n;
                        boolean z9 = of6.a0;
                        if (z8 != z9) {
                            frbVar.n = z9;
                            uf1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uf1Var.getLayoutParams();
                            layoutParams.gravity = (of6.a0 ? 5 : 3) | 48;
                            uf1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            frbVar.setTopPadding(0);
                            frbVar.setBottomPadding(16);
                            break;
                        } else {
                            frbVar.setText(of6.M0(2131743595, null));
                            frbVar.setTopPadding(11);
                            frbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                oj9 oj9Var = (oj9) eVar;
                int i6 = od9Var.f;
                View view3 = od9Var.a;
                if (i6 == 0) {
                    uqb uqbVar = (uqb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < oj9Var.f.size()) {
                            racVar = (rac) oj9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = oj9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < oj9Var.h.size()) {
                            racVar = (rac) oj9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (racVar != null) {
                        String str3 = racVar.c;
                        if (str3 == null) {
                            str3 = racVar.b;
                        }
                        uqbVar.b(str3, racVar.b, false, !z2);
                        uqbVar.setChecked(oj9Var.r.contains(racVar.a));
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
        nsbVar.c(M02, charSequence, true, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new nsb(context) : i != 6 ? new eia(context, (cn9) null) : new frb(context) : new fj5(context) : new tqb(context);
                } else {
                    srb srbVar = new srb(context);
                    srbVar.e = 50;
                    srbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    srbVar.a = textView;
                    uub.X(textView, wtb.G6, null);
                    np8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((of6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = of6.a0;
                    srbVar.addView(textView, sye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    srbVar.b = textView2;
                    uub.X(textView2, wtb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(of6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = of6.a0;
                    srbVar.addView(textView2, sye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    srbVar.c = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, null);
                    srbVar.addView(radioButton, sye.d(20, 20.0f, (of6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    srbVar.h = of6.a0;
                    srbVar.setClipChildren(false);
                    view = srbVar;
                }
                return new vb9(view);
            default:
                if (i == 0) {
                    view2 = new uqb(context);
                } else if (i != 2) {
                    view2 = new eia(context, (cn9) null);
                } else {
                    fj5 fj5Var = new fj5(context);
                    fj5Var.setText(of6.M0(2131752081, null));
                    view2 = fj5Var;
                }
                return new vb9(view2);
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        switch (this.c) {
            case 0:
                View view = od9Var.a;
                if (view instanceof srb) {
                    ((srb) view).c();
                    break;
                }
                break;
        }
    }
}
