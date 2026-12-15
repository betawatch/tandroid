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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a66 extends cg9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ a66(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                int i = eh9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (eh9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ig9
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
                ym9 ym9Var = (ym9) eVar;
                if (!z) {
                    return ym9Var.h.size() + (ym9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = ym9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // ig9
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
                if (z || i != ((ym9) eVar).e) {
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        ei6 ei6Var;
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
        zec zecVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = eh9Var.f;
                View view = eh9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    zvb zvbVar = (zvb) view;
                    zvbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ei6Var = (ei6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = zu2.i(1, i4, languageSelectActivity.h);
                            }
                            ei6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ei6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ei6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ei6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ei6Var != null) {
                        boolean h = ei6Var.h();
                        String str = ei6Var.a;
                        if (h) {
                            zvbVar.b(String.format("%1$s (%2$s)", str, hi6.M0(2131748772, null)), ei6Var.b, !z);
                        } else {
                            zvbVar.b(str, ei6Var.b, !z);
                        }
                    }
                    zvbVar.setChecked(ei6Var == hi6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        avb avbVar = (avb) view;
                        View view2 = avbVar.e;
                        TextView textView = avbVar.d;
                        TextView textView2 = avbVar.c;
                        boolean z4 = avbVar.I;
                        boolean z5 = hi6.a0;
                        if (z4 != z5) {
                            avbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            avbVar.removeView(textView2);
                            boolean z6 = hi6.a0;
                            avbVar.addView(textView2, h3f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : avbVar.F, 0.0f, z6 ? avbVar.F : 70.0f, 0.0f));
                            textView.setGravity(hi6.a0 ? 5 : 3);
                            avbVar.removeView(textView);
                            boolean z7 = hi6.a0;
                            avbVar.addView(textView, h3f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : avbVar.F, 36.0f, z7 ? avbVar.F : 64.0f, 0.0f));
                            avbVar.removeView(view2);
                            avbVar.addView(view2, h3f.d(37, 20.0f, (hi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = hi6.M0(2131744960, null);
                                boolean g0 = languageSelectActivity.g0();
                                if (!languageSelectActivity.h0() && !languageSelectActivity.g0()) {
                                    r6 = false;
                                }
                                avbVar.f(M0, g0, r6);
                                avbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            avbVar.f(hi6.M0(2131744961, null), languageSelectActivity.h0(), true);
                            avbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((vl5) view).setText(hi6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743513 : 2131748775, null));
                        break;
                    } else if (i5 == 4) {
                        uwb uwbVar = (uwb) view;
                        uwbVar.d();
                        HashSet d0 = ym9.d0();
                        String M02 = hi6.M0(2131751317, null);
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
                                        String A0 = xdc.A0(xdc.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = uwbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = bm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = xdc.A0(xdc.F0((String) d0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(hi6.J0(d0.size(), "Languages"), Integer.valueOf(d0.size()));
                        }
                        uwbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((uwb) view).d();
                        break;
                    } else if (i5 == 6) {
                        mvb mvbVar = (mvb) view;
                        gg1 gg1Var = mvbVar.a;
                        boolean z8 = mvbVar.n;
                        boolean z9 = hi6.a0;
                        if (z8 != z9) {
                            mvbVar.n = z9;
                            gg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg1Var.getLayoutParams();
                            layoutParams.gravity = (hi6.a0 ? 5 : 3) | 48;
                            gg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            mvbVar.setTopPadding(0);
                            mvbVar.setBottomPadding(16);
                            break;
                        } else {
                            mvbVar.setText(hi6.M0(2131743512, null));
                            mvbVar.setTopPadding(11);
                            mvbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                ym9 ym9Var = (ym9) eVar;
                int i6 = eh9Var.f;
                View view3 = eh9Var.a;
                if (i6 == 0) {
                    bvb bvbVar = (bvb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < ym9Var.f.size()) {
                            zecVar = (zec) ym9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = ym9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < ym9Var.h.size()) {
                            zecVar = (zec) ym9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (zecVar != null) {
                        String str3 = zecVar.c;
                        if (str3 == null) {
                            str3 = zecVar.b;
                        }
                        bvbVar.b(str3, zecVar.b, false, !z2);
                        bvbVar.setChecked(ym9Var.r.contains(zecVar.a));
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
        uwbVar.c(M02, charSequence, true, false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new uwb(context) : i != 6 ? new zla(context, (ps9) null) : new mvb(context) : new vl5(context) : new avb(context);
                } else {
                    zvb zvbVar = new zvb(context);
                    zvbVar.e = 50;
                    zvbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    zvbVar.a = textView;
                    ezb.X(textView, cyb.A6, null);
                    ct8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((hi6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = hi6.a0;
                    zvbVar.addView(textView, h3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    zvbVar.b = textView2;
                    ezb.X(textView2, cyb.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(hi6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = hi6.a0;
                    zvbVar.addView(textView2, h3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    zvbVar.c = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    ezb.O(radioButton, cyb.a7, cyb.b7, null);
                    zvbVar.addView(radioButton, h3f.d(20, 20.0f, (hi6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    zvbVar.h = hi6.a0;
                    zvbVar.setClipChildren(false);
                    view = zvbVar;
                }
                return new nf9(view);
            default:
                if (i == 0) {
                    view2 = new bvb(context);
                } else if (i != 2) {
                    view2 = new zla(context, (ps9) null);
                } else {
                    vl5 vl5Var = new vl5(context);
                    vl5Var.setText(hi6.M0(2131752083, null));
                    view2 = vl5Var;
                }
                return new nf9(view2);
        }
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                View view = eh9Var.a;
                if (view instanceof zvb) {
                    ((zvb) view).c();
                    break;
                }
                break;
        }
    }
}
