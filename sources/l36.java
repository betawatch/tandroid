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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class l36 extends lc9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ l36(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                int i = pd9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (pd9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // sc9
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
                    if (languageSelectActivity.getMessagesController().M2() && !languageSelectActivity.getMessagesController().N3()) {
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
                pj9 pj9Var = (pj9) eVar;
                if (!z) {
                    return pj9Var.h.size() + (pj9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = pj9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // sc9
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
                            if (!languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().N3()) {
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
                if (z || i != ((pj9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - pl.M(34.0f)) / 2.0f, (r8.x - pl.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        nf6 nf6Var;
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
        sac sacVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = pd9Var.f;
                View view = pd9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    trb trbVar = (trb) view;
                    trbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            nf6Var = (nf6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = zt2.j(1, i4, languageSelectActivity.h);
                            }
                            nf6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (nf6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        nf6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (nf6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (nf6Var != null) {
                        boolean h = nf6Var.h();
                        String str = nf6Var.a;
                        if (h) {
                            trbVar.b(String.format("%1$s (%2$s)", str, qf6.M0(2131748797, null)), nf6Var.b, !z);
                        } else {
                            trbVar.b(str, nf6Var.b, !z);
                        }
                    }
                    trbVar.setChecked(nf6Var == qf6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        uqb uqbVar = (uqb) view;
                        View view2 = uqbVar.e;
                        TextView textView = uqbVar.d;
                        TextView textView2 = uqbVar.c;
                        boolean z4 = uqbVar.I;
                        boolean z5 = qf6.a0;
                        if (z4 != z5) {
                            uqbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            uqbVar.removeView(textView2);
                            boolean z6 = qf6.a0;
                            uqbVar.addView(textView2, sye.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : uqbVar.F, 0.0f, z6 ? uqbVar.F : 70.0f, 0.0f));
                            textView.setGravity(qf6.a0 ? 5 : 3);
                            uqbVar.removeView(textView);
                            boolean z7 = qf6.a0;
                            uqbVar.addView(textView, sye.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : uqbVar.F, 36.0f, z7 ? uqbVar.F : 64.0f, 0.0f));
                            uqbVar.removeView(view2);
                            uqbVar.addView(view2, sye.d(37, 20.0f, (qf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = qf6.M0(2131745039, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                uqbVar.f(M0, f0, r6);
                                uqbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            uqbVar.f(qf6.M0(2131745040, null), languageSelectActivity.g0(), true);
                            uqbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((hj5) view).setText(qf6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743594 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        osb osbVar = (osb) view;
                        osbVar.d();
                        HashSet c0 = pj9.c0();
                        String M02 = qf6.M0(2131751315, null);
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
                                        String z0 = p9c.z0(p9c.E0(str2, zArr, null));
                                        if (z0 != null) {
                                            sb2.append(z0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = osbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = pl.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = p9c.z0(p9c.E0((String) c0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(qf6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        osbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((osb) view).d();
                        break;
                    } else if (i5 == 6) {
                        grb grbVar = (grb) view;
                        vf1 vf1Var = grbVar.a;
                        boolean z8 = grbVar.n;
                        boolean z9 = qf6.a0;
                        if (z8 != z9) {
                            grbVar.n = z9;
                            vf1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vf1Var.getLayoutParams();
                            layoutParams.gravity = (qf6.a0 ? 5 : 3) | 48;
                            vf1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            grbVar.setTopPadding(0);
                            grbVar.setBottomPadding(16);
                            break;
                        } else {
                            grbVar.setText(qf6.M0(2131743593, null));
                            grbVar.setTopPadding(11);
                            grbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                pj9 pj9Var = (pj9) eVar;
                int i6 = pd9Var.f;
                View view3 = pd9Var.a;
                if (i6 == 0) {
                    vqb vqbVar = (vqb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < pj9Var.f.size()) {
                            sacVar = (sac) pj9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = pj9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < pj9Var.h.size()) {
                            sacVar = (sac) pj9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (sacVar != null) {
                        String str3 = sacVar.c;
                        if (str3 == null) {
                            str3 = sacVar.b;
                        }
                        vqbVar.b(str3, sacVar.b, false, !z2);
                        vqbVar.setChecked(pj9Var.r.contains(sacVar.a));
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
        osbVar.c(M02, charSequence, true, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new osb(context) : i != 6 ? new fia(context, (ep9) null) : new grb(context) : new hj5(context) : new uqb(context);
                } else {
                    trb trbVar = new trb(context);
                    trbVar.e = 50;
                    trbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    trbVar.a = textView;
                    uub.X(textView, wtb.G6, null);
                    op8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = qf6.a0;
                    trbVar.addView(textView, sye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    trbVar.b = textView2;
                    uub.X(textView2, wtb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(qf6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = qf6.a0;
                    trbVar.addView(textView2, sye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    trbVar.c = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, null);
                    trbVar.addView(radioButton, sye.d(20, 20.0f, (qf6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    trbVar.h = qf6.a0;
                    trbVar.setClipChildren(false);
                    view = trbVar;
                }
                return new wb9(view);
            default:
                if (i == 0) {
                    view2 = new vqb(context);
                } else if (i != 2) {
                    view2 = new fia(context, (ep9) null);
                } else {
                    hj5 hj5Var = new hj5(context);
                    hj5Var.setText(qf6.M0(2131752081, null));
                    view2 = hj5Var;
                }
                return new wb9(view2);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                View view = pd9Var.a;
                if (view instanceof trb) {
                    ((trb) view).c();
                    break;
                }
                break;
        }
    }
}
