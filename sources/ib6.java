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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ib6 extends an9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ ib6(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
                int i = co9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (co9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gn9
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
                    if (languageSelectActivity.m0() || languageSelectActivity.n0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                au9 au9Var = (au9) eVar;
                if (!z) {
                    return au9Var.h.size() + (au9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = au9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // gn9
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
                            if (languageSelectActivity.m0() || languageSelectActivity.n0()) {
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
                if (z || i != ((au9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - cm.M(34.0f)) / 2.0f, (r8.x - cm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        ln6 ln6Var;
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
        tnc tncVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = co9Var.f;
                View view = co9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    e4c e4cVar = (e4c) view;
                    e4cVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ln6Var = (ln6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = xv2.l(1, i4, languageSelectActivity.h);
                            }
                            ln6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ln6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ln6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ln6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ln6Var != null) {
                        boolean h = ln6Var.h();
                        String str = ln6Var.a;
                        if (h) {
                            e4cVar.b(String.format("%1$s (%2$s)", str, on6.M0(2131748736, null)), ln6Var.b, !z);
                        } else {
                            e4cVar.b(str, ln6Var.b, !z);
                        }
                    }
                    e4cVar.setChecked(ln6Var == on6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        f3c f3cVar = (f3c) view;
                        View view2 = f3cVar.e;
                        TextView textView = f3cVar.d;
                        TextView textView2 = f3cVar.c;
                        boolean z4 = f3cVar.L;
                        boolean z5 = on6.a0;
                        if (z4 != z5) {
                            f3cVar.L = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            f3cVar.removeView(textView2);
                            boolean z6 = on6.a0;
                            f3cVar.addView(textView2, zdf.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : f3cVar.I, 0.0f, z6 ? f3cVar.I : 70.0f, 0.0f));
                            textView.setGravity(on6.a0 ? 5 : 3);
                            f3cVar.removeView(textView);
                            boolean z7 = on6.a0;
                            f3cVar.addView(textView, zdf.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : f3cVar.I, 36.0f, z7 ? f3cVar.I : 64.0f, 0.0f));
                            f3cVar.removeView(view2);
                            f3cVar.addView(view2, zdf.d(37, 20.0f, (on6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = on6.M0(2131744924, null);
                                boolean m0 = languageSelectActivity.m0();
                                if (!languageSelectActivity.n0() && !languageSelectActivity.m0()) {
                                    r6 = false;
                                }
                                f3cVar.f(M0, m0, r6);
                                f3cVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            f3cVar.f(on6.M0(2131744925, null), languageSelectActivity.n0(), true);
                            f3cVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((qq5) view).setText(on6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743477 : 2131748739, null));
                        break;
                    } else if (i5 == 4) {
                        z4c z4cVar = (z4c) view;
                        z4cVar.d();
                        HashSet j0 = au9.j0();
                        String M02 = on6.M0(2131751317, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (j0.size() != 0) {
                                if (j0.size() != 1) {
                                    Iterator it = j0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String A0 = rmc.A0(rmc.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = z4cVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = cm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = rmc.A0(rmc.F0((String) j0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(on6.J0(j0.size(), "Languages"), Integer.valueOf(j0.size()));
                        }
                        z4cVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((z4c) view).d();
                        break;
                    } else if (i5 == 6) {
                        r3c r3cVar = (r3c) view;
                        ah1 ah1Var = r3cVar.a;
                        boolean z8 = r3cVar.n;
                        boolean z9 = on6.a0;
                        if (z8 != z9) {
                            r3cVar.n = z9;
                            ah1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ah1Var.getLayoutParams();
                            layoutParams.gravity = (on6.a0 ? 5 : 3) | 48;
                            ah1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            r3cVar.setTopPadding(0);
                            r3cVar.setBottomPadding(16);
                            break;
                        } else {
                            r3cVar.setText(on6.M0(2131743476, null));
                            r3cVar.setTopPadding(11);
                            r3cVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                au9 au9Var = (au9) eVar;
                int i6 = co9Var.f;
                View view3 = co9Var.a;
                if (i6 == 0) {
                    g3c g3cVar = (g3c) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < au9Var.f.size()) {
                            tncVar = (tnc) au9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = au9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < au9Var.h.size()) {
                            tncVar = (tnc) au9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (tncVar != null) {
                        String str3 = tncVar.c;
                        if (str3 == null) {
                            str3 = tncVar.b;
                        }
                        g3cVar.b(str3, tncVar.b, false, !z2);
                        g3cVar.setChecked(au9Var.r.contains(tncVar.a));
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
        z4cVar.c(M02, charSequence, true, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new z4c(context) : i != 6 ? new aua(context, (le9) null) : new r3c(context) : new qq5(context) : new f3c(context);
                } else {
                    e4c e4cVar = new e4c(context);
                    e4cVar.e = 50;
                    e4cVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    e4cVar.a = textView;
                    m7c.X(textView, j6c.A6, null);
                    wz8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((on6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = on6.a0;
                    e4cVar.addView(textView, zdf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    e4cVar.b = textView2;
                    m7c.X(textView2, j6c.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(on6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = on6.a0;
                    e4cVar.addView(textView2, zdf.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    e4cVar.c = radioButton;
                    radioButton.setSize(cm.M(20.0f));
                    m7c.O(radioButton, j6c.a7, j6c.b7, null);
                    e4cVar.addView(radioButton, zdf.d(20, 20.0f, (on6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    e4cVar.h = on6.a0;
                    e4cVar.setClipChildren(false);
                    view = e4cVar;
                }
                return new lm9(view);
            default:
                if (i == 0) {
                    view2 = new g3c(context);
                } else if (i != 2) {
                    view2 = new aua(context, (le9) null);
                } else {
                    qq5 qq5Var = new qq5(context);
                    qq5Var.setText(on6.M0(2131752083, null));
                    view2 = qq5Var;
                }
                return new lm9(view2);
        }
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        switch (this.c) {
            case 0:
                View view = co9Var.a;
                if (view instanceof e4c) {
                    ((e4c) view).c();
                    break;
                }
                break;
        }
    }
}
