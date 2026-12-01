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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q26 extends sb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ q26(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                int i = yc9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (yc9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // bc9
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
                zi9 zi9Var = (zi9) eVar;
                if (!z) {
                    return zi9Var.h.size() + (zi9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = zi9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // bc9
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
                if (z || i != ((zi9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - gl.M(34.0f)) / 2.0f, (r8.x - gl.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        se6 se6Var;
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
        w9c w9cVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = yc9Var.f;
                View view = yc9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    yqb yqbVar = (yqb) view;
                    yqbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            se6Var = (se6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = et2.k(1, i4, languageSelectActivity.h);
                            }
                            se6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (se6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        se6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (se6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (se6Var != null) {
                        boolean h = se6Var.h();
                        String str = se6Var.a;
                        if (h) {
                            yqbVar.b(String.format("%1$s (%2$s)", str, ve6.M0(2131748797, null)), se6Var.b, !z);
                        } else {
                            yqbVar.b(str, se6Var.b, !z);
                        }
                    }
                    yqbVar.setChecked(se6Var == ve6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        zpb zpbVar = (zpb) view;
                        View view2 = zpbVar.e;
                        TextView textView = zpbVar.d;
                        TextView textView2 = zpbVar.c;
                        boolean z4 = zpbVar.I;
                        boolean z5 = ve6.a0;
                        if (z4 != z5) {
                            zpbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            zpbVar.removeView(textView2);
                            boolean z6 = ve6.a0;
                            zpbVar.addView(textView2, uxe.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : zpbVar.F, 0.0f, z6 ? zpbVar.F : 70.0f, 0.0f));
                            textView.setGravity(ve6.a0 ? 5 : 3);
                            zpbVar.removeView(textView);
                            boolean z7 = ve6.a0;
                            zpbVar.addView(textView, uxe.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : zpbVar.F, 36.0f, z7 ? zpbVar.F : 64.0f, 0.0f));
                            zpbVar.removeView(view2);
                            zpbVar.addView(view2, uxe.d(37, 20.0f, (ve6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = ve6.M0(2131745046, null);
                                boolean e0 = languageSelectActivity.e0();
                                if (!languageSelectActivity.f0() && !languageSelectActivity.e0()) {
                                    r6 = false;
                                }
                                zpbVar.f(M0, e0, r6);
                                zpbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            zpbVar.f(ve6.M0(2131745047, null), languageSelectActivity.f0(), true);
                            zpbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((mi5) view).setText(ve6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743602 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        trb trbVar = (trb) view;
                        trbVar.d();
                        HashSet b0 = zi9.b0();
                        String M02 = ve6.M0(2131751315, null);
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
                                        String z0 = u8c.z0(u8c.E0(str2, zArr, null));
                                        if (z0 != null) {
                                            sb2.append(z0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = trbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = gl.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = u8c.z0(u8c.E0((String) b0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(ve6.J0(b0.size(), "Languages"), Integer.valueOf(b0.size()));
                        }
                        trbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((trb) view).d();
                        break;
                    } else if (i5 == 6) {
                        lqb lqbVar = (lqb) view;
                        hf1 hf1Var = lqbVar.a;
                        boolean z8 = lqbVar.n;
                        boolean z9 = ve6.a0;
                        if (z8 != z9) {
                            lqbVar.n = z9;
                            hf1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hf1Var.getLayoutParams();
                            layoutParams.gravity = (ve6.a0 ? 5 : 3) | 48;
                            hf1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            lqbVar.setTopPadding(0);
                            lqbVar.setBottomPadding(16);
                            break;
                        } else {
                            lqbVar.setText(ve6.M0(2131743601, null));
                            lqbVar.setTopPadding(11);
                            lqbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                zi9 zi9Var = (zi9) eVar;
                int i6 = yc9Var.f;
                View view3 = yc9Var.a;
                if (i6 == 0) {
                    aqb aqbVar = (aqb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < zi9Var.f.size()) {
                            w9cVar = (w9c) zi9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = zi9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < zi9Var.h.size()) {
                            w9cVar = (w9c) zi9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (w9cVar != null) {
                        String str3 = w9cVar.c;
                        if (str3 == null) {
                            str3 = w9cVar.b;
                        }
                        aqbVar.b(str3, w9cVar.b, false, !z2);
                        aqbVar.setChecked(zi9Var.r.contains(w9cVar.a));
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
        trbVar.c(M02, charSequence, true, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new trb(context) : i != 6 ? new oha(context, (mm9) null) : new lqb(context) : new mi5(context) : new zpb(context);
                } else {
                    yqb yqbVar = new yqb(context);
                    yqbVar.e = 50;
                    yqbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    yqbVar.a = textView;
                    aub.X(textView, ctb.G6, null);
                    yo8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((ve6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = ve6.a0;
                    yqbVar.addView(textView, uxe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    yqbVar.b = textView2;
                    aub.X(textView2, ctb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(ve6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = ve6.a0;
                    yqbVar.addView(textView2, uxe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    yqbVar.c = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    aub.O(radioButton, ctb.g7, ctb.h7, null);
                    yqbVar.addView(radioButton, uxe.d(20, 20.0f, (ve6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    yqbVar.h = ve6.a0;
                    yqbVar.setClipChildren(false);
                    view = yqbVar;
                }
                return new db9(view);
            default:
                if (i == 0) {
                    view2 = new aqb(context);
                } else if (i != 2) {
                    view2 = new oha(context, (mm9) null);
                } else {
                    mi5 mi5Var = new mi5(context);
                    mi5Var.setText(ve6.M0(2131752081, null));
                    view2 = mi5Var;
                }
                return new db9(view2);
        }
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                View view = yc9Var.a;
                if (view instanceof yqb) {
                    ((yqb) view).c();
                    break;
                }
                break;
        }
    }
}
