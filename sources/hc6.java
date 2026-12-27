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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hc6 extends on9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ hc6(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                int i = qo9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (qo9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // un9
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
                nu9 nu9Var = (nu9) eVar;
                if (!z) {
                    return nu9Var.h.size() + (nu9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = nu9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // un9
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
                if (z || i != ((nu9) eVar).e) {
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        lo6 lo6Var;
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
        r7e r7eVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = qo9Var.f;
                View view = qo9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    bod bodVar = (bod) view;
                    bodVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            lo6Var = (lo6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = rw2.l(1, i4, languageSelectActivity.h);
                            }
                            lo6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (lo6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        lo6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (lo6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (lo6Var != null) {
                        boolean h = lo6Var.h();
                        String str = lo6Var.a;
                        if (h) {
                            bodVar.b(String.format("%1$s (%2$s)", str, oo6.M0(2131748693, null)), lo6Var.b, !z);
                        } else {
                            bodVar.b(str, lo6Var.b, !z);
                        }
                    }
                    bodVar.setChecked(lo6Var == oo6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        cnd cndVar = (cnd) view;
                        View view2 = cndVar.e;
                        TextView textView = cndVar.d;
                        TextView textView2 = cndVar.c;
                        boolean z4 = cndVar.L;
                        boolean z5 = oo6.a0;
                        if (z4 != z5) {
                            cndVar.L = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            cndVar.removeView(textView2);
                            boolean z6 = oo6.a0;
                            cndVar.addView(textView2, hyg.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : cndVar.I, 0.0f, z6 ? cndVar.I : 70.0f, 0.0f));
                            textView.setGravity(oo6.a0 ? 5 : 3);
                            cndVar.removeView(textView);
                            boolean z7 = oo6.a0;
                            cndVar.addView(textView, hyg.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : cndVar.I, 36.0f, z7 ? cndVar.I : 64.0f, 0.0f));
                            cndVar.removeView(view2);
                            cndVar.addView(view2, hyg.d(37, 20.0f, (oo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = oo6.M0(2131744882, null);
                                boolean n0 = languageSelectActivity.n0();
                                if (!languageSelectActivity.o0() && !languageSelectActivity.n0()) {
                                    r6 = false;
                                }
                                cndVar.f(M0, n0, r6);
                                cndVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            cndVar.f(oo6.M0(2131744883, null), languageSelectActivity.o0(), true);
                            cndVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((mr5) view).setText(oo6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2())) ? 2131743404 : 2131748696, null));
                        break;
                    } else if (i5 == 4) {
                        wod wodVar = (wod) view;
                        wodVar.d();
                        HashSet k0 = nu9.k0();
                        String M02 = oo6.M0(2131751281, null);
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
                                        String B0 = o6e.B0(o6e.G0(str2, zArr, null));
                                        if (B0 != null) {
                                            sb2.append(B0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = wodVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = an.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = o6e.B0(o6e.G0((String) k0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(oo6.J0(k0.size(), "Languages"), Integer.valueOf(k0.size()));
                        }
                        wodVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((wod) view).d();
                        break;
                    } else if (i5 == 6) {
                        ond ondVar = (ond) view;
                        rh1 rh1Var = ondVar.a;
                        boolean z8 = ondVar.n;
                        boolean z9 = oo6.a0;
                        if (z8 != z9) {
                            ondVar.n = z9;
                            rh1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rh1Var.getLayoutParams();
                            layoutParams.gravity = (oo6.a0 ? 5 : 3) | 48;
                            rh1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            ondVar.setTopPadding(0);
                            ondVar.setBottomPadding(16);
                            break;
                        } else {
                            ondVar.setText(oo6.M0(2131743403, null));
                            ondVar.setTopPadding(11);
                            ondVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                nu9 nu9Var = (nu9) eVar;
                int i6 = qo9Var.f;
                View view3 = qo9Var.a;
                if (i6 == 0) {
                    dnd dndVar = (dnd) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < nu9Var.f.size()) {
                            r7eVar = (r7e) nu9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = nu9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < nu9Var.h.size()) {
                            r7eVar = (r7e) nu9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (r7eVar != null) {
                        String str3 = r7eVar.c;
                        if (str3 == null) {
                            str3 = r7eVar.b;
                        }
                        dndVar.b(str3, r7eVar.b, false, !z2);
                        dndVar.setChecked(nu9Var.r.contains(r7eVar.a));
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
        wodVar.c(M02, charSequence, true, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new wod(context) : i != 6 ? new iua(context, (dd9) null) : new ond(context) : new mr5(context) : new cnd(context);
                } else {
                    bod bodVar = new bod(context);
                    bodVar.e = 50;
                    bodVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    bodVar.a = textView;
                    hrd.X(textView, fqd.A6, null);
                    g09.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((oo6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = oo6.a0;
                    bodVar.addView(textView, hyg.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    bodVar.b = textView2;
                    hrd.X(textView2, fqd.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(oo6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = oo6.a0;
                    bodVar.addView(textView2, hyg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    bodVar.c = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    hrd.O(radioButton, fqd.a7, fqd.b7, null);
                    bodVar.addView(radioButton, hyg.d(20, 20.0f, (oo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    bodVar.h = oo6.a0;
                    bodVar.setClipChildren(false);
                    view = bodVar;
                }
                return new zm9(view);
            default:
                if (i == 0) {
                    view2 = new dnd(context);
                } else if (i != 2) {
                    view2 = new iua(context, (dd9) null);
                } else {
                    mr5 mr5Var = new mr5(context);
                    mr5Var.setText(oo6.M0(2131752047, null));
                    view2 = mr5Var;
                }
                return new zm9(view2);
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                View view = qo9Var.a;
                if (view instanceof bod) {
                    ((bod) view).c();
                    break;
                }
                break;
        }
    }
}
