// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ln6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        bib bibVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                nn6 nn6Var = (nn6) obj;
                nn6Var.P.b(nn6Var, true);
                break;
            case 1:
                final yn6 yn6Var = (yn6) obj;
                zn6 zn6Var = yn6Var.O;
                if (yn6Var.n != null) {
                    View view2 = zn6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        wx5 I = wx5.I((ViewGroup) view2, null, yn6Var);
                        if (yn6Var.n.revoked) {
                            String M0 = rf6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: wn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final kxb kxbVar = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = rf6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = rf6.M0(2131751456, null);
                                            alertDialog$Builder.j(rf6.M0(2131751521, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b7 = b6;
                                                    kxb kxbVar2 = kxbVar;
                                                    yn6 yn6Var3 = yn6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            yn6Var3.O.q0(kxbVar2);
                                                            break;
                                                        default:
                                                            yn6Var3.O.l0(kxbVar2);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    j41.j(yn6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            zn6 zn6Var2 = yn6Var4.O;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context = yn6Var4.getContext();
                                                    String str = yn6Var4.n.link;
                                                    zn6Var2.showDialog(new v(yn6Var4, context, str, str, zn6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                qe4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            zn6 zn6Var3 = yn6Var5.O;
                                            kxb kxbVar2 = yn6Var5.n;
                                            i96 i96Var = new i96(1, zn6Var3.n);
                                            i96Var.W = zn6Var3.w0;
                                            i96Var.k0(kxbVar2);
                                            zn6Var3.presentFragment(i96Var);
                                            break;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final kxb kxbVar3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yn6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = rf6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(rf6.M0(2131745552, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    kxb kxbVar22 = kxbVar3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = rf6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: wn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final kxb kxbVar = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = rf6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = rf6.M0(2131751456, null);
                                            alertDialog$Builder.j(rf6.M0(2131751521, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    kxb kxbVar22 = kxbVar;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    j41.j(yn6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            zn6 zn6Var2 = yn6Var4.O;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context = yn6Var4.getContext();
                                                    String str = yn6Var4.n.link;
                                                    zn6Var2.showDialog(new v(yn6Var4, context, str, str, zn6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                qe4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            zn6 zn6Var3 = yn6Var5.O;
                                            kxb kxbVar2 = yn6Var5.n;
                                            i96 i96Var = new i96(1, zn6Var3.n);
                                            i96Var.W = zn6Var3.w0;
                                            i96Var.k0(kxbVar2);
                                            zn6Var3.presentFragment(i96Var);
                                            break;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final kxb kxbVar3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yn6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = rf6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(rf6.M0(2131745552, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    kxb kxbVar22 = kxbVar3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, rf6.M0(2131744981, null), new Runnable() { // from class: wn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final kxb kxbVar = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = rf6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = rf6.M0(2131751456, null);
                                            alertDialog$Builder.j(rf6.M0(2131751521, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    kxb kxbVar22 = kxbVar;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    j41.j(yn6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            zn6 zn6Var2 = yn6Var4.O;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context = yn6Var4.getContext();
                                                    String str = yn6Var4.n.link;
                                                    zn6Var2.showDialog(new v(yn6Var4, context, str, str, zn6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                qe4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            zn6 zn6Var3 = yn6Var5.O;
                                            kxb kxbVar2 = yn6Var5.n;
                                            i96 i96Var = new i96(1, zn6Var3.n);
                                            i96Var.W = zn6Var3.w0;
                                            i96Var.k0(kxbVar2);
                                            zn6Var3.presentFragment(i96Var);
                                            break;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final kxb kxbVar3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yn6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = rf6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(rf6.M0(2131745552, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    kxb kxbVar22 = kxbVar3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, rf6.M0(2131751200, null), new Runnable() { // from class: wn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final kxb kxbVar = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = rf6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = rf6.M0(2131751456, null);
                                            alertDialog$Builder.j(rf6.M0(2131751521, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    kxb kxbVar22 = kxbVar;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    j41.j(yn6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            zn6 zn6Var2 = yn6Var4.O;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context = yn6Var4.getContext();
                                                    String str = yn6Var4.n.link;
                                                    zn6Var2.showDialog(new v(yn6Var4, context, str, str, zn6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                qe4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            zn6 zn6Var3 = yn6Var5.O;
                                            kxb kxbVar2 = yn6Var5.n;
                                            i96 i96Var = new i96(1, zn6Var3.n);
                                            i96Var.W = zn6Var3.w0;
                                            i96Var.k0(kxbVar2);
                                            zn6Var3.presentFragment(i96Var);
                                            break;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final kxb kxbVar3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yn6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = rf6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(rf6.M0(2131745552, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    kxb kxbVar22 = kxbVar3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !yn6Var.n.permanent && zn6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: wn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final kxb kxbVar = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = rf6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = rf6.M0(2131751456, null);
                                            alertDialog$Builder.j(rf6.M0(2131751521, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    kxb kxbVar22 = kxbVar;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    j41.j(yn6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            zn6 zn6Var2 = yn6Var4.O;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context = yn6Var4.getContext();
                                                    String str = yn6Var4.n.link;
                                                    zn6Var2.showDialog(new v(yn6Var4, context, str, str, zn6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                qe4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            zn6 zn6Var3 = yn6Var5.O;
                                            kxb kxbVar2 = yn6Var5.n;
                                            i96 i96Var = new i96(1, zn6Var3.n);
                                            i96Var.W = zn6Var3.w0;
                                            i96Var.k0(kxbVar2);
                                            zn6Var3.presentFragment(i96Var);
                                            break;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final kxb kxbVar3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yn6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = rf6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(rf6.M0(2131745552, null), new te() { // from class: xn6
                                                @Override // te
                                                public final void q(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    kxb kxbVar22 = kxbVar3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            yn6Var32.O.q0(kxbVar22);
                                                            break;
                                                        default:
                                                            yn6Var32.O.l0(kxbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qp8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, rf6.M0(2131745551, null), zn6Var.t0, true);
                        }
                        I.Z(zn6Var.b.c1(yn6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((fy6) obj).dismiss();
                break;
            case 3:
                a97 a97Var = (a97) obj;
                a97.b(a97Var.getContext(), a97Var.a, a97Var.n, false, a97Var.y, new pt6(a97Var, (byte) 9), a97Var.c);
                break;
            case 4:
                da7 da7Var = (da7) obj;
                long j = da7Var.b;
                if (!da7Var.n.K4()) {
                    if (da7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) da7Var.getParentLayout().getFragmentStack().get(da7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof wu1) && ((wu1) eVar).e.id == j) {
                            da7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle i2 = dd8.i(j, "chat_id");
                    i2.putInt("message_id", da7Var.c);
                    i2.putBoolean("need_remove_previous_same_chat_activity", false);
                    da7Var.presentFragment(new wu1(i2));
                    break;
                }
                break;
            case 5:
                ((ga7) obj).dismiss();
                break;
            case 6:
                ((pr7) obj).r0();
                break;
            case 7:
                ((vre) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((n08) obj).onBackPressed();
                break;
            case 9:
                ((t85) obj).run();
                break;
            case 10:
                Pattern pattern = sk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = rf6.M0(2131750511, null);
                alertDialog$Builder.a.X = rf6.M0(2131750510, null);
                alertDialog$Builder.j(rf6.M0(2131751964, null), null);
                alertDialog$Builder.a.show();
                break;
            case 11:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b6 = passcodeActivity.y;
                if (b6 != 1) {
                    if (b6 == 2) {
                        passcodeActivity.B0();
                        break;
                    }
                } else if (!passcodeActivity.I) {
                    passcodeActivity.C0();
                    break;
                } else {
                    passcodeActivity.B0();
                    break;
                }
                break;
            case 12:
                t48 t48Var = (t48) obj;
                if (!t48Var.a.getAnimatedDrawable().m0) {
                    t48Var.a.getAnimatedDrawable().J(0, false, false);
                    t48Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).l0(view);
                break;
            case 14:
                t68 t68Var = (t68) obj;
                if (!t68Var.N) {
                    int i3 = t68Var.Q;
                    if ((i3 != 4 || t68Var.P != 2) && i3 != 0) {
                        t68Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + t68Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + t68Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + t68Var.O);
                            t68Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            sk.r0(t68Var.U, null, rf6.M0(2131747735, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((efb) obj).S();
                break;
            case 16:
                ((fc8) obj).dismiss();
                break;
            case 17:
                ad8 ad8Var = (ad8) obj;
                wu1 wu1Var = ad8Var.L;
                if (wu1Var != null && wu1Var.f8()) {
                    sk.J(ad8Var.getParentActivity(), wu1Var.a(), new wc8(ad8Var, b4));
                    break;
                } else {
                    ad8Var.f0(ad8Var.b, ad8Var.c, true, 0);
                    ad8Var.finishFragment();
                    break;
                }
            case 18:
                qd8 qd8Var = (qd8) obj;
                qd8Var.d = qd8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                qd8Var.b(true);
                qd8Var.c.onClick(qd8Var);
                break;
            case 19:
                qd8 qd8Var2 = (qd8) view;
                int intValue = ((Integer) qd8Var2.getTag()).intValue();
                ge8 ge8Var = (ge8) ((st) obj).e;
                if (intValue == ge8Var.H) {
                    ge8Var.R = qd8Var2.getCurrentColor();
                } else {
                    ge8Var.S = qd8Var2.getCurrentColor();
                }
                ci4 ci4Var = ge8Var.p0;
                if (ci4Var != null) {
                    ci4Var.b(false, false, false);
                }
                ge8Var.g();
                break;
            case 20:
                pe8 pe8Var = (pe8) obj;
                wu1 wu1Var2 = pe8Var.Y;
                if (wu1Var2 != null && wu1Var2.f8()) {
                    sk.J(pe8Var.getParentActivity(), wu1Var2.a(), new he8(pe8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    pe8Var.q0(0, true);
                    break;
                }
                break;
            case 21:
                se8 se8Var = (se8) obj;
                re8 re8Var = se8Var.d;
                if (re8Var != null) {
                    ((ad8) ((st) ((kv7) re8Var).b).e).e0(se8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                ai8 ai8Var = (ai8) obj;
                if (ai8Var != null) {
                    ai8Var.z(0, pm.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((st) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                ki8 ki8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = ki8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.Q2();
                        break;
                    }
                } else {
                    int D = ki8Var.D(indexOf, photoViewer.k0());
                    boolean w = photoViewer.d.w(indexOf);
                    if (indexOf == photoViewer.R4) {
                        photoViewer.R0.b(w, true);
                    }
                    if (D >= 0) {
                        photoViewer.t1.s(D);
                        if (D == 0) {
                            photoViewer.t1.g(0);
                        }
                    }
                    photoViewer.Q2();
                    break;
                }
                break;
            case 24:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((wi8) obj).a.H.url)));
                break;
            case 25:
                ((ij8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((zn1) obj).run();
                break;
            case 27:
                fn8 fn8Var = (fn8) obj;
                boolean[] zArr = fn8Var.x;
                CharSequence[] charSequenceArr = fn8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    in8 in8Var = (in8) view.getParent();
                    rc9 J = fn8Var.c.J(in8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i4 = b - fn8Var.r0;
                        if (fn8Var.M && i4 < fn8Var.y) {
                            int i5 = -fn8Var.S;
                            fn8Var.S = i5;
                            pm.F3(i5, in8Var, null);
                            dy0.H.a();
                            break;
                        } else {
                            fn8Var.b.s(b);
                            int i6 = i4 + 1;
                            System.arraycopy(charSequenceArr, i6, charSequenceArr, i4, (charSequenceArr.length - 1) - i4);
                            System.arraycopy(zArr, i6, zArr, i4, (zArr.length - 1) - i4);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i7 = fn8Var.H - 1;
                            fn8Var.H = i7;
                            if (fn8Var.r != null) {
                                int[] iArr = new int[i7];
                                while (i < i7) {
                                    iArr[i] = fn8Var.r[i >= i4 ? i + 1 : i];
                                    i++;
                                }
                                fn8Var.r = iArr;
                            }
                            if (fn8Var.H == charSequenceArr.length - 1) {
                                fn8Var.b.i((fn8Var.r0 + charSequenceArr.length) - 1);
                            }
                            rc9 N = fn8Var.c.N(b - 1);
                            EditTextBoldCursor textView = in8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof in8) {
                                    ((in8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    fn8Var.r0();
                                    fn8Var.C0();
                                    bibVar = fn8Var.U;
                                    if (bibVar != null) {
                                        bibVar.f();
                                        fn8Var.U.setDelegate(null);
                                    }
                                    fn8Var.b.g(fn8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                pm.x1(textView);
                                fn8Var.t0(true);
                            } else if (fn8Var.F0) {
                                fn8Var.t0(true);
                            }
                            textView.clearFocus();
                            fn8Var.r0();
                            fn8Var.C0();
                            bibVar = fn8Var.U;
                            if (bibVar != null) {
                            }
                            fn8Var.b.g(fn8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((sn8) obj).b(true);
                break;
            default:
                ((sn8) ((to0) obj).c).b(true);
                break;
        }
    }
}
