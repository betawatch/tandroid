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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c56 extends xe9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ c56(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                int i = zf9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (zf9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // df9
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
                    if (languageSelectActivity.g0() || languageSelectActivity.h0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                sl9 sl9Var = (sl9) eVar;
                if (!z) {
                    return sl9Var.h.size() + (sl9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = sl9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // df9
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
                            if (languageSelectActivity.g0() || languageSelectActivity.h0()) {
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
                if (z || i != ((sl9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - am.M(34.0f)) / 2.0f, (r8.x - am.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        gh6 gh6Var;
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
        zcc zccVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = zf9Var.f;
                View view = zf9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    eub eubVar = (eub) view;
                    eubVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            gh6Var = (gh6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = ku2.j(1, i4, languageSelectActivity.h);
                            }
                            gh6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (gh6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        gh6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (gh6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (gh6Var != null) {
                        boolean h = gh6Var.h();
                        String str = gh6Var.a;
                        if (h) {
                            eubVar.b(String.format("%1$s (%2$s)", str, jh6.M0(2131748781, null)), gh6Var.b, !z);
                        } else {
                            eubVar.b(str, gh6Var.b, !z);
                        }
                    }
                    eubVar.setChecked(gh6Var == jh6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        ftb ftbVar = (ftb) view;
                        View view2 = ftbVar.e;
                        TextView textView = ftbVar.d;
                        TextView textView2 = ftbVar.c;
                        boolean z4 = ftbVar.I;
                        boolean z5 = jh6.a0;
                        if (z4 != z5) {
                            ftbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            ftbVar.removeView(textView2);
                            boolean z6 = jh6.a0;
                            ftbVar.addView(textView2, b1f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : ftbVar.F, 0.0f, z6 ? ftbVar.F : 70.0f, 0.0f));
                            textView.setGravity(jh6.a0 ? 5 : 3);
                            ftbVar.removeView(textView);
                            boolean z7 = jh6.a0;
                            ftbVar.addView(textView, b1f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : ftbVar.F, 36.0f, z7 ? ftbVar.F : 64.0f, 0.0f));
                            ftbVar.removeView(view2);
                            ftbVar.addView(view2, b1f.d(37, 20.0f, (jh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = jh6.M0(2131744976, null);
                                boolean g0 = languageSelectActivity.g0();
                                if (!languageSelectActivity.h0() && !languageSelectActivity.g0()) {
                                    r6 = false;
                                }
                                ftbVar.f(M0, g0, r6);
                                ftbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            ftbVar.f(jh6.M0(2131744977, null), languageSelectActivity.h0(), true);
                            ftbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((yk5) view).setText(jh6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743529 : 2131748784, null));
                        break;
                    } else if (i5 == 4) {
                        avb avbVar = (avb) view;
                        avbVar.d();
                        HashSet d0 = sl9.d0();
                        String M02 = jh6.M0(2131751317, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (d0.size() != 0) {
                                if (d0.size() != 1) {
                                    Iterator it = d0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String A0 = xbc.A0(xbc.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = avbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = am.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = xbc.A0(xbc.F0((String) d0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(jh6.J0(d0.size(), "Languages"), Integer.valueOf(d0.size()));
                        }
                        avbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((avb) view).d();
                        break;
                    } else if (i5 == 6) {
                        rtb rtbVar = (rtb) view;
                        cg1 cg1Var = rtbVar.a;
                        boolean z8 = rtbVar.n;
                        boolean z9 = jh6.a0;
                        if (z8 != z9) {
                            rtbVar.n = z9;
                            cg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cg1Var.getLayoutParams();
                            layoutParams.gravity = (jh6.a0 ? 5 : 3) | 48;
                            cg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            rtbVar.setTopPadding(0);
                            rtbVar.setBottomPadding(16);
                            break;
                        } else {
                            rtbVar.setText(jh6.M0(2131743528, null));
                            rtbVar.setTopPadding(11);
                            rtbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                sl9 sl9Var = (sl9) eVar;
                int i6 = zf9Var.f;
                View view3 = zf9Var.a;
                if (i6 == 0) {
                    gtb gtbVar = (gtb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < sl9Var.f.size()) {
                            zccVar = (zcc) sl9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = sl9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < sl9Var.h.size()) {
                            zccVar = (zcc) sl9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (zccVar != null) {
                        String str3 = zccVar.c;
                        if (str3 == null) {
                            str3 = zccVar.b;
                        }
                        gtbVar.b(str3, zccVar.b, false, !z2);
                        gtbVar.setChecked(sl9Var.r.contains(zccVar.a));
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
        avbVar.c(M02, charSequence, true, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new avb(context) : i != 6 ? new mka(context, (gp9) null) : new rtb(context) : new yk5(context) : new ftb(context);
                } else {
                    eub eubVar = new eub(context);
                    eubVar.e = 50;
                    eubVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    eubVar.a = textView;
                    hxb.X(textView, jwb.G6, null);
                    zr8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = jh6.a0;
                    eubVar.addView(textView, b1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    eubVar.b = textView2;
                    hxb.X(textView2, jwb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(jh6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = jh6.a0;
                    eubVar.addView(textView2, b1f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    eubVar.c = radioButton;
                    radioButton.setSize(am.M(20.0f));
                    hxb.O(radioButton, jwb.g7, jwb.h7, null);
                    eubVar.addView(radioButton, b1f.d(20, 20.0f, (jh6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    eubVar.h = jh6.a0;
                    eubVar.setClipChildren(false);
                    view = eubVar;
                }
                return new ie9(view);
            default:
                if (i == 0) {
                    view2 = new gtb(context);
                } else if (i != 2) {
                    view2 = new mka(context, (gp9) null);
                } else {
                    yk5 yk5Var = new yk5(context);
                    yk5Var.setText(jh6.M0(2131752083, null));
                    view2 = yk5Var;
                }
                return new ie9(view2);
        }
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                View view = zf9Var.a;
                if (view instanceof eub) {
                    ((eub) view).c();
                    break;
                }
                break;
        }
    }
}
