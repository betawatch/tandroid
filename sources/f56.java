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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f56 extends gf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ f56(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                int i = ig9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (ig9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // mf9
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
                am9 am9Var = (am9) eVar;
                if (!z) {
                    return am9Var.h.size() + (am9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = am9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // mf9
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
                if (z || i != ((am9) eVar).e) {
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        hh6 hh6Var;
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
        fdc fdcVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = ig9Var.f;
                View view = ig9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    jub jubVar = (jub) view;
                    jubVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            hh6Var = (hh6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = lu2.j(1, i4, languageSelectActivity.h);
                            }
                            hh6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (hh6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        hh6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (hh6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (hh6Var != null) {
                        boolean h = hh6Var.h();
                        String str = hh6Var.a;
                        if (h) {
                            jubVar.b(String.format("%1$s (%2$s)", str, kh6.M0(2131748789, null)), hh6Var.b, !z);
                        } else {
                            jubVar.b(str, hh6Var.b, !z);
                        }
                    }
                    jubVar.setChecked(hh6Var == kh6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        ktb ktbVar = (ktb) view;
                        View view2 = ktbVar.e;
                        TextView textView = ktbVar.d;
                        TextView textView2 = ktbVar.c;
                        boolean z4 = ktbVar.I;
                        boolean z5 = kh6.a0;
                        if (z4 != z5) {
                            ktbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            ktbVar.removeView(textView2);
                            boolean z6 = kh6.a0;
                            ktbVar.addView(textView2, k1f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : ktbVar.F, 0.0f, z6 ? ktbVar.F : 70.0f, 0.0f));
                            textView.setGravity(kh6.a0 ? 5 : 3);
                            ktbVar.removeView(textView);
                            boolean z7 = kh6.a0;
                            ktbVar.addView(textView, k1f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : ktbVar.F, 36.0f, z7 ? ktbVar.F : 64.0f, 0.0f));
                            ktbVar.removeView(view2);
                            ktbVar.addView(view2, k1f.d(37, 20.0f, (kh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = kh6.M0(2131744990, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                ktbVar.f(M0, f0, r6);
                                ktbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            ktbVar.f(kh6.M0(2131744991, null), languageSelectActivity.g0(), true);
                            ktbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((zk5) view).setText(kh6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743543 : 2131748792, null));
                        break;
                    } else if (i5 == 4) {
                        evb evbVar = (evb) view;
                        evbVar.d();
                        HashSet c0 = am9.c0();
                        String M02 = kh6.M0(2131751316, null);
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
                                        String A0 = dcc.A0(dcc.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = evbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = bm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = dcc.A0(dcc.F0((String) c0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(kh6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        evbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((evb) view).d();
                        break;
                    } else if (i5 == 6) {
                        wtb wtbVar = (wtb) view;
                        eg1 eg1Var = wtbVar.a;
                        boolean z8 = wtbVar.n;
                        boolean z9 = kh6.a0;
                        if (z8 != z9) {
                            wtbVar.n = z9;
                            eg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eg1Var.getLayoutParams();
                            layoutParams.gravity = (kh6.a0 ? 5 : 3) | 48;
                            eg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            wtbVar.setTopPadding(0);
                            wtbVar.setBottomPadding(16);
                            break;
                        } else {
                            wtbVar.setText(kh6.M0(2131743542, null));
                            wtbVar.setTopPadding(11);
                            wtbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                am9 am9Var = (am9) eVar;
                int i6 = ig9Var.f;
                View view3 = ig9Var.a;
                if (i6 == 0) {
                    ltb ltbVar = (ltb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < am9Var.f.size()) {
                            fdcVar = (fdc) am9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = am9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < am9Var.h.size()) {
                            fdcVar = (fdc) am9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (fdcVar != null) {
                        String str3 = fdcVar.c;
                        if (str3 == null) {
                            str3 = fdcVar.b;
                        }
                        ltbVar.b(str3, fdcVar.b, false, !z2);
                        ltbVar.setChecked(am9Var.r.contains(fdcVar.a));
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
        evbVar.c(M02, charSequence, true, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new evb(context) : i != 6 ? new ska(context, (op9) null) : new wtb(context) : new zk5(context) : new ktb(context);
                } else {
                    jub jubVar = new jub(context);
                    jubVar.e = 50;
                    jubVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    jubVar.a = textView;
                    lxb.X(textView, nwb.G6, null);
                    js8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((kh6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = kh6.a0;
                    jubVar.addView(textView, k1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    jubVar.b = textView2;
                    lxb.X(textView2, nwb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(kh6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = kh6.a0;
                    jubVar.addView(textView2, k1f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    jubVar.c = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    lxb.O(radioButton, nwb.g7, nwb.h7, null);
                    jubVar.addView(radioButton, k1f.d(20, 20.0f, (kh6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    jubVar.h = kh6.a0;
                    jubVar.setClipChildren(false);
                    view = jubVar;
                }
                return new re9(view);
            default:
                if (i == 0) {
                    view2 = new ltb(context);
                } else if (i != 2) {
                    view2 = new ska(context, (op9) null);
                } else {
                    zk5 zk5Var = new zk5(context);
                    zk5Var.setText(kh6.M0(2131752082, null));
                    view2 = zk5Var;
                }
                return new re9(view2);
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                View view = ig9Var.a;
                if (view instanceof jub) {
                    ((jub) view).c();
                    break;
                }
                break;
        }
    }
}
