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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gl6(Object obj, byte b) {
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
        tcb tcbVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                il6 il6Var = (il6) obj;
                il6Var.P.b(il6Var, true);
                break;
            case 1:
                final tl6 tl6Var = (tl6) obj;
                ul6 ul6Var = tl6Var.O;
                if (tl6Var.n != null) {
                    View view2 = ul6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        uv5 I = uv5.I((ViewGroup) view2, null, tl6Var);
                        if (tl6Var.n.revoked) {
                            String M0 = md6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: rl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final tl6 tl6Var2 = tl6Var;
                                            final cvb cvbVar = tl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = md6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = md6.M0(2131751456, null);
                                            alertDialog$Builder.j(md6.M0(2131751521, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b7 = b6;
                                                    cvb cvbVar2 = cvbVar;
                                                    tl6 tl6Var3 = tl6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            tl6Var3.O.r0(cvbVar2);
                                                            break;
                                                        default:
                                                            tl6Var3.O.k0(cvbVar2);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            tl6 tl6Var3 = tl6Var;
                                            try {
                                                if (tl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tl6Var3.n.link));
                                                    d41.j(tl6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tl6 tl6Var4 = tl6Var;
                                            ul6 ul6Var2 = tl6Var4.O;
                                            try {
                                                if (tl6Var4.n.link != null) {
                                                    Context context = tl6Var4.getContext();
                                                    String str = tl6Var4.n.link;
                                                    ul6Var2.showDialog(new v(tl6Var4, context, str, str, ul6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                xc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tl6 tl6Var5 = tl6Var;
                                            ul6 ul6Var3 = tl6Var5.O;
                                            cvb cvbVar2 = tl6Var5.n;
                                            f76 f76Var = new f76(1, ul6Var3.n);
                                            f76Var.W = ul6Var3.w0;
                                            f76Var.j0(cvbVar2);
                                            ul6Var3.presentFragment(f76Var);
                                            break;
                                        default:
                                            final tl6 tl6Var6 = tl6Var;
                                            final cvb cvbVar3 = tl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = md6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = md6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(md6.M0(2131745552, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    cvb cvbVar22 = cvbVar3;
                                                    tl6 tl6Var32 = tl6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = md6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: rl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final tl6 tl6Var2 = tl6Var;
                                            final cvb cvbVar = tl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = md6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = md6.M0(2131751456, null);
                                            alertDialog$Builder.j(md6.M0(2131751521, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    cvb cvbVar22 = cvbVar;
                                                    tl6 tl6Var32 = tl6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            tl6 tl6Var3 = tl6Var;
                                            try {
                                                if (tl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tl6Var3.n.link));
                                                    d41.j(tl6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tl6 tl6Var4 = tl6Var;
                                            ul6 ul6Var2 = tl6Var4.O;
                                            try {
                                                if (tl6Var4.n.link != null) {
                                                    Context context = tl6Var4.getContext();
                                                    String str = tl6Var4.n.link;
                                                    ul6Var2.showDialog(new v(tl6Var4, context, str, str, ul6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                xc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tl6 tl6Var5 = tl6Var;
                                            ul6 ul6Var3 = tl6Var5.O;
                                            cvb cvbVar2 = tl6Var5.n;
                                            f76 f76Var = new f76(1, ul6Var3.n);
                                            f76Var.W = ul6Var3.w0;
                                            f76Var.j0(cvbVar2);
                                            ul6Var3.presentFragment(f76Var);
                                            break;
                                        default:
                                            final tl6 tl6Var6 = tl6Var;
                                            final cvb cvbVar3 = tl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = md6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = md6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(md6.M0(2131745552, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    cvb cvbVar22 = cvbVar3;
                                                    tl6 tl6Var32 = tl6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, md6.M0(2131744981, null), new Runnable() { // from class: rl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final tl6 tl6Var2 = tl6Var;
                                            final cvb cvbVar = tl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = md6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = md6.M0(2131751456, null);
                                            alertDialog$Builder.j(md6.M0(2131751521, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    cvb cvbVar22 = cvbVar;
                                                    tl6 tl6Var32 = tl6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            tl6 tl6Var3 = tl6Var;
                                            try {
                                                if (tl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tl6Var3.n.link));
                                                    d41.j(tl6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tl6 tl6Var4 = tl6Var;
                                            ul6 ul6Var2 = tl6Var4.O;
                                            try {
                                                if (tl6Var4.n.link != null) {
                                                    Context context = tl6Var4.getContext();
                                                    String str = tl6Var4.n.link;
                                                    ul6Var2.showDialog(new v(tl6Var4, context, str, str, ul6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                xc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tl6 tl6Var5 = tl6Var;
                                            ul6 ul6Var3 = tl6Var5.O;
                                            cvb cvbVar2 = tl6Var5.n;
                                            f76 f76Var = new f76(1, ul6Var3.n);
                                            f76Var.W = ul6Var3.w0;
                                            f76Var.j0(cvbVar2);
                                            ul6Var3.presentFragment(f76Var);
                                            break;
                                        default:
                                            final tl6 tl6Var6 = tl6Var;
                                            final cvb cvbVar3 = tl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = md6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = md6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(md6.M0(2131745552, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    cvb cvbVar22 = cvbVar3;
                                                    tl6 tl6Var32 = tl6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, md6.M0(2131751200, null), new Runnable() { // from class: rl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final tl6 tl6Var2 = tl6Var;
                                            final cvb cvbVar = tl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = md6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = md6.M0(2131751456, null);
                                            alertDialog$Builder.j(md6.M0(2131751521, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    cvb cvbVar22 = cvbVar;
                                                    tl6 tl6Var32 = tl6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            tl6 tl6Var3 = tl6Var;
                                            try {
                                                if (tl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tl6Var3.n.link));
                                                    d41.j(tl6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tl6 tl6Var4 = tl6Var;
                                            ul6 ul6Var2 = tl6Var4.O;
                                            try {
                                                if (tl6Var4.n.link != null) {
                                                    Context context = tl6Var4.getContext();
                                                    String str = tl6Var4.n.link;
                                                    ul6Var2.showDialog(new v(tl6Var4, context, str, str, ul6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                xc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tl6 tl6Var5 = tl6Var;
                                            ul6 ul6Var3 = tl6Var5.O;
                                            cvb cvbVar2 = tl6Var5.n;
                                            f76 f76Var = new f76(1, ul6Var3.n);
                                            f76Var.W = ul6Var3.w0;
                                            f76Var.j0(cvbVar2);
                                            ul6Var3.presentFragment(f76Var);
                                            break;
                                        default:
                                            final tl6 tl6Var6 = tl6Var;
                                            final cvb cvbVar3 = tl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = md6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = md6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(md6.M0(2131745552, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    cvb cvbVar22 = cvbVar3;
                                                    tl6 tl6Var32 = tl6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !tl6Var.n.permanent && ul6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: rl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final tl6 tl6Var2 = tl6Var;
                                            final cvb cvbVar = tl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = md6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = md6.M0(2131751456, null);
                                            alertDialog$Builder.j(md6.M0(2131751521, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b6;
                                                    cvb cvbVar22 = cvbVar;
                                                    tl6 tl6Var32 = tl6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            tl6 tl6Var3 = tl6Var;
                                            try {
                                                if (tl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tl6Var3.n.link));
                                                    d41.j(tl6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tl6 tl6Var4 = tl6Var;
                                            ul6 ul6Var2 = tl6Var4.O;
                                            try {
                                                if (tl6Var4.n.link != null) {
                                                    Context context = tl6Var4.getContext();
                                                    String str = tl6Var4.n.link;
                                                    ul6Var2.showDialog(new v(tl6Var4, context, str, str, ul6Var2.getResourceProvider(), (byte) 6));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                xc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tl6 tl6Var5 = tl6Var;
                                            ul6 ul6Var3 = tl6Var5.O;
                                            cvb cvbVar2 = tl6Var5.n;
                                            f76 f76Var = new f76(1, ul6Var3.n);
                                            f76Var.W = ul6Var3.w0;
                                            f76Var.j0(cvbVar2);
                                            ul6Var3.presentFragment(f76Var);
                                            break;
                                        default:
                                            final tl6 tl6Var6 = tl6Var;
                                            final cvb cvbVar3 = tl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = md6.M0(2131745554, null);
                                            alertDialog$Builder2.a.V = md6.M0(2131745551, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(md6.M0(2131745552, null), new te() { // from class: sl6
                                                @Override // te
                                                public final void r(bf bfVar, int i2) {
                                                    byte b72 = b7;
                                                    cvb cvbVar22 = cvbVar3;
                                                    tl6 tl6Var32 = tl6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            tl6Var32.O.r0(cvbVar22);
                                                            break;
                                                        default:
                                                            tl6Var32.O.k0(cvbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            qm8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, md6.M0(2131745551, null), ul6Var.t0, true);
                        }
                        I.Z(ul6Var.b.c1(tl6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((xv6) obj).dismiss();
                break;
            case 3:
                m67 m67Var = (m67) obj;
                m67.b(m67Var.getContext(), m67Var.a, m67Var.n, false, m67Var.y, new ht6(m67Var, (byte) 8), m67Var.c);
                break;
            case 4:
                o77 o77Var = (o77) obj;
                long j = o77Var.b;
                if (!o77Var.n.K4()) {
                    if (o77Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) o77Var.getParentLayout().getFragmentStack().get(o77Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof ku1) && ((ku1) eVar).e.id == j) {
                            o77Var.finishFragment();
                            break;
                        }
                    }
                    Bundle i2 = s98.i(j, "chat_id");
                    i2.putInt("message_id", o77Var.c);
                    i2.putBoolean("need_remove_previous_same_chat_activity", false);
                    o77Var.presentFragment(new ku1(i2));
                    break;
                }
                break;
            case 5:
                ((r77) obj).dismiss();
                break;
            case 6:
                ((cp7) obj).s0();
                break;
            case 7:
                ((ase) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((xx7) obj).onBackPressed();
                break;
            case 9:
                ((x65) obj).run();
                break;
            case 10:
                Pattern pattern = sk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = md6.M0(2131750511, null);
                alertDialog$Builder.a.X = md6.M0(2131750510, null);
                alertDialog$Builder.j(md6.M0(2131751964, null), null);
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
                d28 d28Var = (d28) obj;
                if (!d28Var.a.getAnimatedDrawable().m0) {
                    d28Var.a.getAnimatedDrawable().J(0, false, false);
                    d28Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).k0(view);
                break;
            case 14:
                e48 e48Var = (e48) obj;
                if (!e48Var.N) {
                    int i3 = e48Var.Q;
                    if ((i3 != 4 || e48Var.P != 2) && i3 != 0) {
                        e48Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + e48Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + e48Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + e48Var.O);
                            e48Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            sk.r0(e48Var.U, null, md6.M0(2131747735, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((v9b) obj).S();
                break;
            case 16:
                ((n98) obj).dismiss();
                break;
            case 17:
                ja8 ja8Var = (ja8) obj;
                ku1 ku1Var = ja8Var.L;
                if (ku1Var != null && ku1Var.f8()) {
                    sk.J(ja8Var.getParentActivity(), ku1Var.a(), new fa8(ja8Var, b4));
                    break;
                } else {
                    ja8Var.g0(ja8Var.b, ja8Var.c, true, 0);
                    ja8Var.finishFragment();
                    break;
                }
            case 18:
                ya8 ya8Var = (ya8) obj;
                ya8Var.d = ya8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                ya8Var.b(true);
                ya8Var.c.onClick(ya8Var);
                break;
            case 19:
                ya8 ya8Var2 = (ya8) view;
                int intValue = ((Integer) ya8Var2.getTag()).intValue();
                ob8 ob8Var = (ob8) ((st) obj).e;
                if (intValue == ob8Var.H) {
                    ob8Var.R = ya8Var2.getCurrentColor();
                } else {
                    ob8Var.S = ya8Var2.getCurrentColor();
                }
                jg4 jg4Var = ob8Var.p0;
                if (jg4Var != null) {
                    jg4Var.b(false, false, false);
                }
                ob8Var.d();
                break;
            case 20:
                wb8 wb8Var = (wb8) obj;
                ku1 ku1Var2 = wb8Var.Y;
                if (ku1Var2 != null && ku1Var2.f8()) {
                    sk.J(wb8Var.getParentActivity(), ku1Var2.a(), new pb8(wb8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    wb8Var.r0(0, true);
                    break;
                }
                break;
            case 21:
                zb8 zb8Var = (zb8) obj;
                yb8 yb8Var = zb8Var.d;
                if (yb8Var != null) {
                    ((ja8) ((st) ((ws7) yb8Var).b).e).e0(zb8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                gf8 gf8Var = (gf8) obj;
                if (gf8Var != null) {
                    gf8Var.z(0, pm.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((st) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                qf8 qf8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = qf8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.Q2();
                        break;
                    }
                } else {
                    int D = qf8Var.D(indexOf, photoViewer.m0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((cg8) obj).a.H.url)));
                break;
            case 25:
                ((og8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((sn1) obj).run();
                break;
            case 27:
                gk8 gk8Var = (gk8) obj;
                boolean[] zArr = gk8Var.x;
                CharSequence[] charSequenceArr = gk8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    jk8 jk8Var = (jk8) view.getParent();
                    z89 J = gk8Var.c.J(jk8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i4 = b - gk8Var.r0;
                        if (gk8Var.M && i4 < gk8Var.y) {
                            int i5 = -gk8Var.S;
                            gk8Var.S = i5;
                            pm.F3(i5, jk8Var, null);
                            yx0.H.a();
                            break;
                        } else {
                            gk8Var.b.s(b);
                            int i6 = i4 + 1;
                            System.arraycopy(charSequenceArr, i6, charSequenceArr, i4, (charSequenceArr.length - 1) - i4);
                            System.arraycopy(zArr, i6, zArr, i4, (zArr.length - 1) - i4);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i7 = gk8Var.H - 1;
                            gk8Var.H = i7;
                            if (gk8Var.r != null) {
                                int[] iArr = new int[i7];
                                while (i < i7) {
                                    iArr[i] = gk8Var.r[i >= i4 ? i + 1 : i];
                                    i++;
                                }
                                gk8Var.r = iArr;
                            }
                            if (gk8Var.H == charSequenceArr.length - 1) {
                                gk8Var.b.i((gk8Var.r0 + charSequenceArr.length) - 1);
                            }
                            z89 N = gk8Var.c.N(b - 1);
                            EditTextBoldCursor textView = jk8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof jk8) {
                                    ((jk8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    gk8Var.s0();
                                    gk8Var.D0();
                                    tcbVar = gk8Var.U;
                                    if (tcbVar != null) {
                                        tcbVar.f();
                                        gk8Var.U.setDelegate(null);
                                    }
                                    gk8Var.b.g(gk8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                pm.x1(textView);
                                gk8Var.u0(true);
                            } else if (gk8Var.F0) {
                                gk8Var.u0(true);
                            }
                            textView.clearFocus();
                            gk8Var.s0();
                            gk8Var.D0();
                            tcbVar = gk8Var.U;
                            if (tcbVar != null) {
                            }
                            gk8Var.b.g(gk8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((tk8) obj).b(true);
                break;
            default:
                ((tk8) ((qo0) obj).c).b(true);
                break;
        }
    }
}
