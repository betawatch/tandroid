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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jc6 extends no9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ jc6(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                int i = pp9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (pp9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // to9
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
                if (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2()) {
                    int i2 = languageSelectActivity.getMessagesController().R2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().Q2() && !languageSelectActivity.getMessagesController().T3()) {
                        i2++;
                    }
                    if (languageSelectActivity.n0() || languageSelectActivity.o0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                mv9 mv9Var = (mv9) eVar;
                if (!z) {
                    return mv9Var.h.size() + (mv9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = mv9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // to9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().R2()) {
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
                            if (!languageSelectActivity.getMessagesController().Q2() || languageSelectActivity.getMessagesController().T3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.n0() || languageSelectActivity.o0()) {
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
                if (z || i != ((mv9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - an.M(34.0f)) / 2.0f, (r8.x - an.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        no6 no6Var;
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
        d9e d9eVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = pp9Var.f;
                View view = pp9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    kpd kpdVar = (kpd) view;
                    kpdVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            no6Var = (no6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = sw2.l(1, i4, languageSelectActivity.h);
                            }
                            no6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (no6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        no6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (no6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (no6Var != null) {
                        boolean h = no6Var.h();
                        String str = no6Var.a;
                        if (h) {
                            kpdVar.b(String.format("%1$s (%2$s)", str, qo6.M0(2131748693, null)), no6Var.b, !z);
                        } else {
                            kpdVar.b(str, no6Var.b, !z);
                        }
                    }
                    kpdVar.setChecked(no6Var == qo6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        lod lodVar = (lod) view;
                        View view2 = lodVar.e;
                        TextView textView = lodVar.d;
                        TextView textView2 = lodVar.c;
                        boolean z4 = lodVar.L;
                        boolean z5 = qo6.a0;
                        if (z4 != z5) {
                            lodVar.L = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            lodVar.removeView(textView2);
                            boolean z6 = qo6.a0;
                            lodVar.addView(textView2, tzg.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : lodVar.I, 0.0f, z6 ? lodVar.I : 70.0f, 0.0f));
                            textView.setGravity(qo6.a0 ? 5 : 3);
                            lodVar.removeView(textView);
                            boolean z7 = qo6.a0;
                            lodVar.addView(textView, tzg.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : lodVar.I, 36.0f, z7 ? lodVar.I : 64.0f, 0.0f));
                            lodVar.removeView(view2);
                            lodVar.addView(view2, tzg.d(37, 20.0f, (qo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = qo6.M0(2131744882, null);
                                boolean n0 = languageSelectActivity.n0();
                                if (!languageSelectActivity.o0() && !languageSelectActivity.n0()) {
                                    r6 = false;
                                }
                                lodVar.f(M0, n0, r6);
                                lodVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            lodVar.f(qo6.M0(2131744883, null), languageSelectActivity.o0(), true);
                            lodVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((or5) view).setText(qo6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2())) ? 2131743404 : 2131748696, null));
                        break;
                    } else if (i5 == 4) {
                        fqd fqdVar = (fqd) view;
                        fqdVar.d();
                        HashSet k0 = mv9.k0();
                        String M02 = qo6.M0(2131751281, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (k0.size() != 0) {
                                if (k0.size() != 1) {
                                    Iterator it = k0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String B0 = a8e.B0(a8e.G0(str2, zArr, null));
                                        if (B0 != null) {
                                            sb2.append(B0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = fqdVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = an.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = a8e.B0(a8e.G0((String) k0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(qo6.J0(k0.size(), "Languages"), Integer.valueOf(k0.size()));
                        }
                        fqdVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((fqd) view).d();
                        break;
                    } else if (i5 == 6) {
                        xod xodVar = (xod) view;
                        sh1 sh1Var = xodVar.a;
                        boolean z8 = xodVar.n;
                        boolean z9 = qo6.a0;
                        if (z8 != z9) {
                            xodVar.n = z9;
                            sh1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sh1Var.getLayoutParams();
                            layoutParams.gravity = (qo6.a0 ? 5 : 3) | 48;
                            sh1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            xodVar.setTopPadding(0);
                            xodVar.setBottomPadding(16);
                            break;
                        } else {
                            xodVar.setText(qo6.M0(2131743403, null));
                            xodVar.setTopPadding(11);
                            xodVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                mv9 mv9Var = (mv9) eVar;
                int i6 = pp9Var.f;
                View view3 = pp9Var.a;
                if (i6 == 0) {
                    mod modVar = (mod) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < mv9Var.f.size()) {
                            d9eVar = (d9e) mv9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = mv9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < mv9Var.h.size()) {
                            d9eVar = (d9e) mv9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (d9eVar != null) {
                        String str3 = d9eVar.c;
                        if (str3 == null) {
                            str3 = d9eVar.b;
                        }
                        modVar.b(str3, d9eVar.b, false, !z2);
                        modVar.setChecked(mv9Var.r.contains(d9eVar.a));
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
        fqdVar.c(M02, charSequence, true, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new fqd(context) : i != 6 ? new iva(context, (de9) null) : new xod(context) : new or5(context) : new lod(context);
                } else {
                    kpd kpdVar = new kpd(context);
                    kpdVar.e = 50;
                    kpdVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    kpdVar.a = textView;
                    qsd.X(textView, ord.A6, null);
                    g19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = qo6.a0;
                    kpdVar.addView(textView, tzg.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    kpdVar.b = textView2;
                    qsd.X(textView2, ord.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(qo6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = qo6.a0;
                    kpdVar.addView(textView2, tzg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    kpdVar.c = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    qsd.O(radioButton, ord.a7, ord.b7, null);
                    kpdVar.addView(radioButton, tzg.d(20, 20.0f, (qo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    kpdVar.h = qo6.a0;
                    kpdVar.setClipChildren(false);
                    view = kpdVar;
                }
                return new yn9(view);
            default:
                if (i == 0) {
                    view2 = new mod(context);
                } else if (i != 2) {
                    view2 = new iva(context, (de9) null);
                } else {
                    or5 or5Var = new or5(context);
                    or5Var.setText(qo6.M0(2131752047, null));
                    view2 = or5Var;
                }
                return new yn9(view2);
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                View view = pp9Var.a;
                if (view instanceof kpd) {
                    ((kpd) view).c();
                    break;
                }
                break;
        }
    }
}
