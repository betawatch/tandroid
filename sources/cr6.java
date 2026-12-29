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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cr6(Object obj, byte b) {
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
        mpb mpbVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                fr6 fr6Var = (fr6) obj;
                fr6Var.P.b(fr6Var, true);
                break;
            case 1:
                final rr6 rr6Var = (rr6) obj;
                sr6 sr6Var = rr6Var.O;
                if (rr6Var.n != null) {
                    View view2 = sr6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        h16 I = h16.I((ViewGroup) view2, null, rr6Var);
                        if (rr6Var.n.revoked) {
                            String M0 = fj6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: or6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final rr6 rr6Var2 = rr6Var;
                                            final o2c o2cVar = rr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rr6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = fj6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = fj6.M0(2131751456, null);
                                            alertDialog$Builder.j(fj6.M0(2131751521, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b7 = b6;
                                                    o2c o2cVar2 = o2cVar;
                                                    rr6 rr6Var3 = rr6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            rr6Var3.O.r0(o2cVar2);
                                                            break;
                                                        default:
                                                            rr6Var3.O.m0(o2cVar2);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            rr6 rr6Var3 = rr6Var;
                                            try {
                                                if (rr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rr6Var3.n.link));
                                                    v41.j(rr6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            rr6 rr6Var4 = rr6Var;
                                            sr6 sr6Var2 = rr6Var4.O;
                                            try {
                                                if (rr6Var4.n.link != null) {
                                                    Context context = rr6Var4.getContext();
                                                    String str = rr6Var4.n.link;
                                                    sr6Var2.showDialog(new qr6(rr6Var4, context, str, str, sr6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ug4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            rr6 rr6Var5 = rr6Var;
                                            sr6 sr6Var3 = rr6Var5.O;
                                            o2c o2cVar2 = rr6Var5.n;
                                            wc6 wc6Var = new wc6(1, sr6Var3.n);
                                            wc6Var.W = sr6Var3.w0;
                                            wc6Var.l0(o2cVar2);
                                            sr6Var3.presentFragment(wc6Var);
                                            break;
                                        default:
                                            final rr6 rr6Var6 = rr6Var;
                                            final o2c o2cVar3 = rr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rr6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = fj6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(fj6.M0(2131745552, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    o2c o2cVar22 = o2cVar3;
                                                    rr6 rr6Var32 = rr6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = fj6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: or6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final rr6 rr6Var2 = rr6Var;
                                            final o2c o2cVar = rr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rr6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = fj6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = fj6.M0(2131751456, null);
                                            alertDialog$Builder.j(fj6.M0(2131751521, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    o2c o2cVar22 = o2cVar;
                                                    rr6 rr6Var32 = rr6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            rr6 rr6Var3 = rr6Var;
                                            try {
                                                if (rr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rr6Var3.n.link));
                                                    v41.j(rr6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            rr6 rr6Var4 = rr6Var;
                                            sr6 sr6Var2 = rr6Var4.O;
                                            try {
                                                if (rr6Var4.n.link != null) {
                                                    Context context = rr6Var4.getContext();
                                                    String str = rr6Var4.n.link;
                                                    sr6Var2.showDialog(new qr6(rr6Var4, context, str, str, sr6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ug4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            rr6 rr6Var5 = rr6Var;
                                            sr6 sr6Var3 = rr6Var5.O;
                                            o2c o2cVar2 = rr6Var5.n;
                                            wc6 wc6Var = new wc6(1, sr6Var3.n);
                                            wc6Var.W = sr6Var3.w0;
                                            wc6Var.l0(o2cVar2);
                                            sr6Var3.presentFragment(wc6Var);
                                            break;
                                        default:
                                            final rr6 rr6Var6 = rr6Var;
                                            final o2c o2cVar3 = rr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rr6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = fj6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(fj6.M0(2131745552, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    o2c o2cVar22 = o2cVar3;
                                                    rr6 rr6Var32 = rr6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, fj6.M0(2131744981, null), new Runnable() { // from class: or6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final rr6 rr6Var2 = rr6Var;
                                            final o2c o2cVar = rr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rr6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = fj6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = fj6.M0(2131751456, null);
                                            alertDialog$Builder.j(fj6.M0(2131751521, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    o2c o2cVar22 = o2cVar;
                                                    rr6 rr6Var32 = rr6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            rr6 rr6Var3 = rr6Var;
                                            try {
                                                if (rr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rr6Var3.n.link));
                                                    v41.j(rr6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            rr6 rr6Var4 = rr6Var;
                                            sr6 sr6Var2 = rr6Var4.O;
                                            try {
                                                if (rr6Var4.n.link != null) {
                                                    Context context = rr6Var4.getContext();
                                                    String str = rr6Var4.n.link;
                                                    sr6Var2.showDialog(new qr6(rr6Var4, context, str, str, sr6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ug4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            rr6 rr6Var5 = rr6Var;
                                            sr6 sr6Var3 = rr6Var5.O;
                                            o2c o2cVar2 = rr6Var5.n;
                                            wc6 wc6Var = new wc6(1, sr6Var3.n);
                                            wc6Var.W = sr6Var3.w0;
                                            wc6Var.l0(o2cVar2);
                                            sr6Var3.presentFragment(wc6Var);
                                            break;
                                        default:
                                            final rr6 rr6Var6 = rr6Var;
                                            final o2c o2cVar3 = rr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rr6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = fj6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(fj6.M0(2131745552, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    o2c o2cVar22 = o2cVar3;
                                                    rr6 rr6Var32 = rr6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, fj6.M0(2131751200, null), new Runnable() { // from class: or6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final rr6 rr6Var2 = rr6Var;
                                            final o2c o2cVar = rr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rr6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = fj6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = fj6.M0(2131751456, null);
                                            alertDialog$Builder.j(fj6.M0(2131751521, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    o2c o2cVar22 = o2cVar;
                                                    rr6 rr6Var32 = rr6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            rr6 rr6Var3 = rr6Var;
                                            try {
                                                if (rr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rr6Var3.n.link));
                                                    v41.j(rr6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            rr6 rr6Var4 = rr6Var;
                                            sr6 sr6Var2 = rr6Var4.O;
                                            try {
                                                if (rr6Var4.n.link != null) {
                                                    Context context = rr6Var4.getContext();
                                                    String str = rr6Var4.n.link;
                                                    sr6Var2.showDialog(new qr6(rr6Var4, context, str, str, sr6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ug4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            rr6 rr6Var5 = rr6Var;
                                            sr6 sr6Var3 = rr6Var5.O;
                                            o2c o2cVar2 = rr6Var5.n;
                                            wc6 wc6Var = new wc6(1, sr6Var3.n);
                                            wc6Var.W = sr6Var3.w0;
                                            wc6Var.l0(o2cVar2);
                                            sr6Var3.presentFragment(wc6Var);
                                            break;
                                        default:
                                            final rr6 rr6Var6 = rr6Var;
                                            final o2c o2cVar3 = rr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rr6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = fj6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(fj6.M0(2131745552, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    o2c o2cVar22 = o2cVar3;
                                                    rr6 rr6Var32 = rr6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !rr6Var.n.permanent && sr6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: or6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final rr6 rr6Var2 = rr6Var;
                                            final o2c o2cVar = rr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rr6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = fj6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = fj6.M0(2131751456, null);
                                            alertDialog$Builder.j(fj6.M0(2131751521, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    o2c o2cVar22 = o2cVar;
                                                    rr6 rr6Var32 = rr6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            rr6 rr6Var3 = rr6Var;
                                            try {
                                                if (rr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rr6Var3.n.link));
                                                    v41.j(rr6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            rr6 rr6Var4 = rr6Var;
                                            sr6 sr6Var2 = rr6Var4.O;
                                            try {
                                                if (rr6Var4.n.link != null) {
                                                    Context context = rr6Var4.getContext();
                                                    String str = rr6Var4.n.link;
                                                    sr6Var2.showDialog(new qr6(rr6Var4, context, str, str, sr6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ug4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            rr6 rr6Var5 = rr6Var;
                                            sr6 sr6Var3 = rr6Var5.O;
                                            o2c o2cVar2 = rr6Var5.n;
                                            wc6 wc6Var = new wc6(1, sr6Var3.n);
                                            wc6Var.W = sr6Var3.w0;
                                            wc6Var.l0(o2cVar2);
                                            sr6Var3.presentFragment(wc6Var);
                                            break;
                                        default:
                                            final rr6 rr6Var6 = rr6Var;
                                            final o2c o2cVar3 = rr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rr6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = fj6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(fj6.M0(2131745552, null), new re() { // from class: pr6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    o2c o2cVar22 = o2cVar3;
                                                    rr6 rr6Var32 = rr6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            rr6Var32.O.r0(o2cVar22);
                                                            break;
                                                        default:
                                                            rr6Var32.O.m0(o2cVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            nu8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, fj6.M0(2131745551, null), sr6Var.t0, true);
                        }
                        I.Z(sr6Var.b.c1(rr6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((c27) obj).dismiss();
                break;
            case 3:
                ed7 ed7Var = (ed7) obj;
                ed7.b(ed7Var.getContext(), ed7Var.a, ed7Var.n, false, ed7Var.y, new yv6(ed7Var, (byte) 12), ed7Var.c);
                break;
            case 4:
                je7 je7Var = (je7) obj;
                long j = je7Var.b;
                if (!je7Var.n.K4()) {
                    if (je7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) je7Var.getParentLayout().getFragmentStack().get(je7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof yv1) && ((yv1) eVar).e.id == j) {
                            je7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = zt6.k(j, "chat_id");
                    k.putInt("message_id", je7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    je7Var.presentFragment(new yv1(k));
                    break;
                }
                break;
            case 5:
                ((me7) obj).dismiss();
                break;
            case 6:
                ((yv7) obj).s0();
                break;
            case 7:
                ((tie) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((x48) obj).onBackPressed();
                break;
            case 9:
                ((nb5) obj).run();
                break;
            case 10:
                Pattern pattern = qk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = fj6.M0(2131750511, null);
                alertDialog$Builder.a.X = fj6.M0(2131750510, null);
                alertDialog$Builder.j(fj6.M0(2131751964, null), null);
                alertDialog$Builder.a.show();
                break;
            case 11:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b6 = passcodeActivity.y;
                if (b6 != 1) {
                    if (b6 == 2) {
                        passcodeActivity.C0();
                        break;
                    }
                } else if (!passcodeActivity.I) {
                    passcodeActivity.D0();
                    break;
                } else {
                    passcodeActivity.C0();
                    break;
                }
                break;
            case 12:
                e98 e98Var = (e98) obj;
                if (!e98Var.a.getAnimatedDrawable().m0) {
                    e98Var.a.getAnimatedDrawable().J(0, false, false);
                    e98Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).m0(view);
                break;
            case 14:
                ib8 ib8Var = (ib8) obj;
                if (!ib8Var.N) {
                    int i2 = ib8Var.Q;
                    if ((i2 != 4 || ib8Var.P != 2) && i2 != 0) {
                        ib8Var.t();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + ib8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + ib8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + ib8Var.O);
                            ib8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            qk.r0(ib8Var.U, null, fj6.M0(2131747735, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((lmb) obj).S();
                break;
            case 16:
                ((bh8) obj).dismiss();
                break;
            case 17:
                wh8 wh8Var = (wh8) obj;
                yv1 yv1Var = wh8Var.L;
                if (yv1Var != null && yv1Var.f8()) {
                    qk.J(wh8Var.getParentActivity(), yv1Var.a(), new sh8(wh8Var, b4));
                    break;
                } else {
                    wh8Var.i0(wh8Var.b, wh8Var.c, true, 0);
                    wh8Var.finishFragment();
                    break;
                }
            case 18:
                mi8 mi8Var = (mi8) obj;
                mi8Var.d = mi8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                mi8Var.b(true);
                mi8Var.c.onClick(mi8Var);
                break;
            case 19:
                mi8 mi8Var2 = (mi8) view;
                int intValue = ((Integer) mi8Var2.getTag()).intValue();
                cj8 cj8Var = (cj8) ((n82) obj).e;
                if (intValue == cj8Var.H) {
                    cj8Var.R = mi8Var2.getCurrentColor();
                } else {
                    cj8Var.S = mi8Var2.getCurrentColor();
                }
                mk4 mk4Var = cj8Var.p0;
                if (mk4Var != null) {
                    mk4Var.b(false, false, false);
                }
                cj8Var.d();
                break;
            case 20:
                kj8 kj8Var = (kj8) obj;
                yv1 yv1Var2 = kj8Var.Y;
                if (yv1Var2 != null && yv1Var2.f8()) {
                    qk.J(kj8Var.getParentActivity(), yv1Var2.a(), new dj8(kj8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    kj8Var.r0(0, true);
                    break;
                }
                break;
            case 21:
                nj8 nj8Var = (nj8) obj;
                mj8 mj8Var = nj8Var.d;
                if (mj8Var != null) {
                    ((wh8) ((n82) ((c18) mj8Var).b).e).h0(nj8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                vm8 vm8Var = (vm8) obj;
                if (vm8Var != null) {
                    vm8Var.z(0, nm.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((n82) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                fn8 fn8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = fn8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.Q2();
                        break;
                    }
                } else {
                    int D = fn8Var.D(indexOf, photoViewer.m0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((qn8) obj).a.H.url)));
                break;
            case 25:
                ((co8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((so1) obj).run();
                break;
            case 27:
                as8 as8Var = (as8) obj;
                boolean[] zArr = as8Var.x;
                CharSequence[] charSequenceArr = as8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    ds8 ds8Var = (ds8) view.getParent();
                    ci9 J = as8Var.c.J(ds8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i3 = b - as8Var.r0;
                        if (as8Var.M && i3 < as8Var.y) {
                            int i4 = -as8Var.S;
                            as8Var.S = i4;
                            nm.F3(i4, ds8Var, null);
                            oy0.H.a();
                            break;
                        } else {
                            as8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = as8Var.H - 1;
                            as8Var.H = i6;
                            if (as8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = as8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                as8Var.r = iArr;
                            }
                            if (as8Var.H == charSequenceArr.length - 1) {
                                as8Var.b.i((as8Var.r0 + charSequenceArr.length) - 1);
                            }
                            ci9 N = as8Var.c.N(b - 1);
                            EditTextBoldCursor textView = ds8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof ds8) {
                                    ((ds8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    as8Var.s0();
                                    as8Var.D0();
                                    mpbVar = as8Var.U;
                                    if (mpbVar != null) {
                                        mpbVar.f();
                                        as8Var.U.setDelegate(null);
                                    }
                                    as8Var.b.g(as8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                nm.x1(textView);
                                as8Var.u0(true);
                            } else if (as8Var.F0) {
                                as8Var.u0(true);
                            }
                            textView.clearFocus();
                            as8Var.s0();
                            as8Var.D0();
                            mpbVar = as8Var.U;
                            if (mpbVar != null) {
                            }
                            as8Var.b.g(as8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((ns8) obj).b(true);
                break;
            default:
                ((ns8) ((ap0) obj).c).b(true);
                break;
        }
    }
}
