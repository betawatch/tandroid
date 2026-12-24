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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p66 extends ai9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ p66(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                int i = cj9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (cj9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gi9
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
                if (languageSelectActivity.getMessagesController().O2() || languageSelectActivity.getMessagesController().N2()) {
                    int i2 = languageSelectActivity.getMessagesController().O2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().N2() && !languageSelectActivity.getMessagesController().P3()) {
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
                yo9 yo9Var = (yo9) eVar;
                if (!z) {
                    return yo9Var.h.size() + (yo9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = yo9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // gi9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().O2() || languageSelectActivity.getMessagesController().N2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().O2()) {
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
                            if (!languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().P3()) {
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
                if (z || i != ((yo9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - bm.M(34.0f)) / 2.0f, (r8.x - bm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        ti6 ti6Var;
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
        shc shcVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = cj9Var.f;
                View view = cj9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    kyb kybVar = (kyb) view;
                    kybVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ti6Var = (ti6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = xu2.i(1, i4, languageSelectActivity.h);
                            }
                            ti6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ti6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ti6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ti6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ti6Var != null) {
                        boolean h = ti6Var.h();
                        String str = ti6Var.a;
                        if (h) {
                            kybVar.b(String.format("%1$s (%2$s)", str, wi6.M0(2131748723, null)), ti6Var.b, !z);
                        } else {
                            kybVar.b(str, ti6Var.b, !z);
                        }
                    }
                    kybVar.setChecked(ti6Var == wi6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        kxb kxbVar = (kxb) view;
                        View view2 = kxbVar.e;
                        TextView textView = kxbVar.d;
                        TextView textView2 = kxbVar.c;
                        boolean z4 = kxbVar.I;
                        boolean z5 = wi6.a0;
                        if (z4 != z5) {
                            kxbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            kxbVar.removeView(textView2);
                            boolean z6 = wi6.a0;
                            kxbVar.addView(textView2, o6f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : kxbVar.F, 0.0f, z6 ? kxbVar.F : 70.0f, 0.0f));
                            textView.setGravity(wi6.a0 ? 5 : 3);
                            kxbVar.removeView(textView);
                            boolean z7 = wi6.a0;
                            kxbVar.addView(textView, o6f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : kxbVar.F, 36.0f, z7 ? kxbVar.F : 64.0f, 0.0f));
                            kxbVar.removeView(view2);
                            kxbVar.addView(view2, o6f.d(37, 20.0f, (wi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = wi6.M0(2131744910, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                kxbVar.f(M0, f0, r6);
                                kxbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            kxbVar.f(wi6.M0(2131744911, null), languageSelectActivity.g0(), true);
                            kxbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((jm5) view).setText(wi6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().O2() || languageSelectActivity.getMessagesController().N2())) ? 2131743432 : 2131748726, null));
                        break;
                    } else if (i5 == 4) {
                        fzb fzbVar = (fzb) view;
                        fzbVar.d();
                        HashSet c0 = yo9.c0();
                        String M02 = wi6.M0(2131751314, null);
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
                                        String B0 = qgc.B0(qgc.G0(str2, zArr, null));
                                        if (B0 != null) {
                                            sb2.append(B0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = fzbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = bm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = qgc.B0(qgc.G0((String) c0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(wi6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        fzbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((fzb) view).d();
                        break;
                    } else if (i5 == 6) {
                        wxb wxbVar = (wxb) view;
                        dg1 dg1Var = wxbVar.a;
                        boolean z8 = wxbVar.n;
                        boolean z9 = wi6.a0;
                        if (z8 != z9) {
                            wxbVar.n = z9;
                            dg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dg1Var.getLayoutParams();
                            layoutParams.gravity = (wi6.a0 ? 5 : 3) | 48;
                            dg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            wxbVar.setTopPadding(0);
                            wxbVar.setBottomPadding(16);
                            break;
                        } else {
                            wxbVar.setText(wi6.M0(2131743431, null));
                            wxbVar.setTopPadding(11);
                            wxbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                yo9 yo9Var = (yo9) eVar;
                int i6 = cj9Var.f;
                View view3 = cj9Var.a;
                if (i6 == 0) {
                    lxb lxbVar = (lxb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < yo9Var.f.size()) {
                            shcVar = (shc) yo9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = yo9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < yo9Var.h.size()) {
                            shcVar = (shc) yo9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (shcVar != null) {
                        String str3 = shcVar.c;
                        if (str3 == null) {
                            str3 = shcVar.b;
                        }
                        lxbVar.b(str3, shcVar.b, false, !z2);
                        lxbVar.setChecked(yo9Var.r.contains(shcVar.a));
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
        fzbVar.c(M02, charSequence, true, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new fzb(context) : i != 6 ? new aoa(context, (nu9) null) : new wxb(context) : new jm5(context) : new kxb(context);
                } else {
                    kyb kybVar = new kyb(context);
                    kybVar.e = 50;
                    kybVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    kybVar.a = textView;
                    r1c.X(textView, p0c.A6, null);
                    vu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = wi6.a0;
                    kybVar.addView(textView, o6f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    kybVar.b = textView2;
                    r1c.X(textView2, p0c.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(wi6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = wi6.a0;
                    kybVar.addView(textView2, o6f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    kybVar.c = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    r1c.O(radioButton, p0c.a7, p0c.b7, null);
                    kybVar.addView(radioButton, o6f.d(20, 20.0f, (wi6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    kybVar.h = wi6.a0;
                    kybVar.setClipChildren(false);
                    view = kybVar;
                }
                return new lh9(view);
            default:
                if (i == 0) {
                    view2 = new lxb(context);
                } else if (i != 2) {
                    view2 = new aoa(context, (nu9) null);
                } else {
                    jm5 jm5Var = new jm5(context);
                    jm5Var.setText(wi6.M0(2131752080, null));
                    view2 = jm5Var;
                }
                return new lh9(view2);
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                View view = cj9Var.a;
                if (view instanceof kyb) {
                    ((kyb) view).c();
                    break;
                }
                break;
        }
    }
}
