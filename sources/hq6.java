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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hq6(Object obj, byte b) {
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
        enb enbVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                kq6 kq6Var = (kq6) obj;
                kq6Var.P.b(kq6Var, true);
                break;
            case 1:
                final wq6 wq6Var = (wq6) obj;
                xq6 xq6Var = wq6Var.O;
                if (wq6Var.n != null) {
                    View view2 = xq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        g16 I = g16.I((ViewGroup) view2, null, wq6Var);
                        if (wq6Var.n.revoked) {
                            String M0 = ki6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: tq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final wq6 wq6Var2 = wq6Var;
                                            final xzb xzbVar = wq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wq6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = ki6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = ki6.M0(2131751456, null);
                                            alertDialog$Builder.j(ki6.M0(2131751521, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b7 = b6;
                                                    xzb xzbVar2 = xzbVar;
                                                    wq6 wq6Var3 = wq6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            wq6Var3.O.r0(xzbVar2);
                                                            break;
                                                        default:
                                                            wq6Var3.O.m0(xzbVar2);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            wq6 wq6Var3 = wq6Var;
                                            try {
                                                if (wq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wq6Var3.n.link));
                                                    u41.j(wq6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wq6 wq6Var4 = wq6Var;
                                            xq6 xq6Var2 = wq6Var4.O;
                                            try {
                                                if (wq6Var4.n.link != null) {
                                                    Context context = wq6Var4.getContext();
                                                    String str = wq6Var4.n.link;
                                                    xq6Var2.showDialog(new vq6(wq6Var4, context, str, str, xq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wq6 wq6Var5 = wq6Var;
                                            xq6 xq6Var3 = wq6Var5.O;
                                            xzb xzbVar2 = wq6Var5.n;
                                            sc6 sc6Var = new sc6(1, xq6Var3.n);
                                            sc6Var.W = xq6Var3.w0;
                                            sc6Var.l0(xzbVar2);
                                            xq6Var3.presentFragment(sc6Var);
                                            break;
                                        default:
                                            final wq6 wq6Var6 = wq6Var;
                                            final xzb xzbVar3 = wq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wq6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = ki6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(ki6.M0(2131745585, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    xzb xzbVar22 = xzbVar3;
                                                    wq6 wq6Var32 = wq6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = ki6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: tq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final wq6 wq6Var2 = wq6Var;
                                            final xzb xzbVar = wq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wq6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = ki6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = ki6.M0(2131751456, null);
                                            alertDialog$Builder.j(ki6.M0(2131751521, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    xzb xzbVar22 = xzbVar;
                                                    wq6 wq6Var32 = wq6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            wq6 wq6Var3 = wq6Var;
                                            try {
                                                if (wq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wq6Var3.n.link));
                                                    u41.j(wq6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wq6 wq6Var4 = wq6Var;
                                            xq6 xq6Var2 = wq6Var4.O;
                                            try {
                                                if (wq6Var4.n.link != null) {
                                                    Context context = wq6Var4.getContext();
                                                    String str = wq6Var4.n.link;
                                                    xq6Var2.showDialog(new vq6(wq6Var4, context, str, str, xq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wq6 wq6Var5 = wq6Var;
                                            xq6 xq6Var3 = wq6Var5.O;
                                            xzb xzbVar2 = wq6Var5.n;
                                            sc6 sc6Var = new sc6(1, xq6Var3.n);
                                            sc6Var.W = xq6Var3.w0;
                                            sc6Var.l0(xzbVar2);
                                            xq6Var3.presentFragment(sc6Var);
                                            break;
                                        default:
                                            final wq6 wq6Var6 = wq6Var;
                                            final xzb xzbVar3 = wq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wq6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = ki6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(ki6.M0(2131745585, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    xzb xzbVar22 = xzbVar3;
                                                    wq6 wq6Var32 = wq6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, ki6.M0(2131745014, null), new Runnable() { // from class: tq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final wq6 wq6Var2 = wq6Var;
                                            final xzb xzbVar = wq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wq6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = ki6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = ki6.M0(2131751456, null);
                                            alertDialog$Builder.j(ki6.M0(2131751521, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    xzb xzbVar22 = xzbVar;
                                                    wq6 wq6Var32 = wq6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            wq6 wq6Var3 = wq6Var;
                                            try {
                                                if (wq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wq6Var3.n.link));
                                                    u41.j(wq6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wq6 wq6Var4 = wq6Var;
                                            xq6 xq6Var2 = wq6Var4.O;
                                            try {
                                                if (wq6Var4.n.link != null) {
                                                    Context context = wq6Var4.getContext();
                                                    String str = wq6Var4.n.link;
                                                    xq6Var2.showDialog(new vq6(wq6Var4, context, str, str, xq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wq6 wq6Var5 = wq6Var;
                                            xq6 xq6Var3 = wq6Var5.O;
                                            xzb xzbVar2 = wq6Var5.n;
                                            sc6 sc6Var = new sc6(1, xq6Var3.n);
                                            sc6Var.W = xq6Var3.w0;
                                            sc6Var.l0(xzbVar2);
                                            xq6Var3.presentFragment(sc6Var);
                                            break;
                                        default:
                                            final wq6 wq6Var6 = wq6Var;
                                            final xzb xzbVar3 = wq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wq6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = ki6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(ki6.M0(2131745585, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    xzb xzbVar22 = xzbVar3;
                                                    wq6 wq6Var32 = wq6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, ki6.M0(2131751200, null), new Runnable() { // from class: tq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final wq6 wq6Var2 = wq6Var;
                                            final xzb xzbVar = wq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wq6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = ki6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = ki6.M0(2131751456, null);
                                            alertDialog$Builder.j(ki6.M0(2131751521, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    xzb xzbVar22 = xzbVar;
                                                    wq6 wq6Var32 = wq6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            wq6 wq6Var3 = wq6Var;
                                            try {
                                                if (wq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wq6Var3.n.link));
                                                    u41.j(wq6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wq6 wq6Var4 = wq6Var;
                                            xq6 xq6Var2 = wq6Var4.O;
                                            try {
                                                if (wq6Var4.n.link != null) {
                                                    Context context = wq6Var4.getContext();
                                                    String str = wq6Var4.n.link;
                                                    xq6Var2.showDialog(new vq6(wq6Var4, context, str, str, xq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wq6 wq6Var5 = wq6Var;
                                            xq6 xq6Var3 = wq6Var5.O;
                                            xzb xzbVar2 = wq6Var5.n;
                                            sc6 sc6Var = new sc6(1, xq6Var3.n);
                                            sc6Var.W = xq6Var3.w0;
                                            sc6Var.l0(xzbVar2);
                                            xq6Var3.presentFragment(sc6Var);
                                            break;
                                        default:
                                            final wq6 wq6Var6 = wq6Var;
                                            final xzb xzbVar3 = wq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wq6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = ki6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(ki6.M0(2131745585, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    xzb xzbVar22 = xzbVar3;
                                                    wq6 wq6Var32 = wq6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !wq6Var.n.permanent && xq6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: tq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final wq6 wq6Var2 = wq6Var;
                                            final xzb xzbVar = wq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wq6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = ki6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = ki6.M0(2131751456, null);
                                            alertDialog$Builder.j(ki6.M0(2131751521, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b6;
                                                    xzb xzbVar22 = xzbVar;
                                                    wq6 wq6Var32 = wq6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            wq6 wq6Var3 = wq6Var;
                                            try {
                                                if (wq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wq6Var3.n.link));
                                                    u41.j(wq6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wq6 wq6Var4 = wq6Var;
                                            xq6 xq6Var2 = wq6Var4.O;
                                            try {
                                                if (wq6Var4.n.link != null) {
                                                    Context context = wq6Var4.getContext();
                                                    String str = wq6Var4.n.link;
                                                    xq6Var2.showDialog(new vq6(wq6Var4, context, str, str, xq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wq6 wq6Var5 = wq6Var;
                                            xq6 xq6Var3 = wq6Var5.O;
                                            xzb xzbVar2 = wq6Var5.n;
                                            sc6 sc6Var = new sc6(1, xq6Var3.n);
                                            sc6Var.W = xq6Var3.w0;
                                            sc6Var.l0(xzbVar2);
                                            xq6Var3.presentFragment(sc6Var);
                                            break;
                                        default:
                                            final wq6 wq6Var6 = wq6Var;
                                            final xzb xzbVar3 = wq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wq6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = ki6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(ki6.M0(2131745585, null), new re() { // from class: uq6
                                                @Override // re
                                                public final void u(ze zeVar, int i2) {
                                                    byte b72 = b7;
                                                    xzb xzbVar22 = xzbVar3;
                                                    wq6 wq6Var32 = wq6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            wq6Var32.O.r0(xzbVar22);
                                                            break;
                                                        default:
                                                            wq6Var32.O.m0(xzbVar22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vs8.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, ki6.M0(2131745584, null), xq6Var.t0, true);
                        }
                        I.Z(xq6Var.b.c1(wq6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((v07) obj).dismiss();
                break;
            case 3:
                yb7 yb7Var = (yb7) obj;
                yb7.b(yb7Var.getContext(), yb7Var.a, yb7Var.n, false, yb7Var.y, new av6(yb7Var, (byte) 10), yb7Var.c);
                break;
            case 4:
                dd7 dd7Var = (dd7) obj;
                long j = dd7Var.b;
                if (!dd7Var.n.J4()) {
                    if (dd7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) dd7Var.getParentLayout().getFragmentStack().get(dd7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof yv1) && ((yv1) eVar).e.id == j) {
                            dd7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = ss6.k(j, "chat_id");
                    k.putInt("message_id", dd7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    dd7Var.presentFragment(new yv1(k));
                    break;
                }
                break;
            case 5:
                ((gd7) obj).dismiss();
                break;
            case 6:
                ((qu7) obj).s0();
                break;
            case 7:
                ((xfe) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((g38) obj).onBackPressed();
                break;
            case 9:
                ((lb5) obj).run();
                break;
            case 10:
                Pattern pattern = qk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = ki6.M0(2131750511, null);
                alertDialog$Builder.a.X = ki6.M0(2131750510, null);
                alertDialog$Builder.j(ki6.M0(2131751964, null), null);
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
                m78 m78Var = (m78) obj;
                if (!m78Var.a.getAnimatedDrawable().m0) {
                    m78Var.a.getAnimatedDrawable().J(0, false, false);
                    m78Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).m0(view);
                break;
            case 14:
                q98 q98Var = (q98) obj;
                if (!q98Var.N) {
                    int i2 = q98Var.Q;
                    if ((i2 != 4 || q98Var.P != 2) && i2 != 0) {
                        q98Var.t();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + q98Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + q98Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + q98Var.O);
                            q98Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            qk.r0(q98Var.U, null, ki6.M0(2131747768, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((qkb) obj).S();
                break;
            case 16:
                ((jf8) obj).dismiss();
                break;
            case 17:
                eg8 eg8Var = (eg8) obj;
                yv1 yv1Var = eg8Var.L;
                if (yv1Var != null && yv1Var.f8()) {
                    qk.J(eg8Var.getParentActivity(), yv1Var.a(), new ag8(eg8Var, b4));
                    break;
                } else {
                    eg8Var.i0(eg8Var.b, eg8Var.c, true, 0);
                    eg8Var.finishFragment();
                    break;
                }
            case 18:
                tg8 tg8Var = (tg8) obj;
                tg8Var.d = tg8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                tg8Var.b(true);
                tg8Var.c.onClick(tg8Var);
                break;
            case 19:
                tg8 tg8Var2 = (tg8) view;
                int intValue = ((Integer) tg8Var2.getTag()).intValue();
                kh8 kh8Var = (kh8) ((m82) obj).e;
                if (intValue == kh8Var.H) {
                    kh8Var.R = tg8Var2.getCurrentColor();
                } else {
                    kh8Var.S = tg8Var2.getCurrentColor();
                }
                lk4 lk4Var = kh8Var.p0;
                if (lk4Var != null) {
                    lk4Var.b(false, false, false);
                }
                kh8Var.d();
                break;
            case 20:
                sh8 sh8Var = (sh8) obj;
                yv1 yv1Var2 = sh8Var.Y;
                if (yv1Var2 != null && yv1Var2.f8()) {
                    qk.J(sh8Var.getParentActivity(), yv1Var2.a(), new lh8(sh8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    sh8Var.r0(0, true);
                    break;
                }
                break;
            case 21:
                vh8 vh8Var = (vh8) obj;
                uh8 uh8Var = vh8Var.d;
                if (uh8Var != null) {
                    ((eg8) ((m82) ((e58) uh8Var).b).e).h0(vh8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                dl8 dl8Var = (dl8) obj;
                if (dl8Var != null) {
                    dl8Var.z(0, nm.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((m82) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                nl8 nl8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = nl8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.P2();
                        break;
                    }
                } else {
                    int D = nl8Var.D(indexOf, photoViewer.m0());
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
                    photoViewer.P2();
                    break;
                }
                break;
            case 24:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((yl8) obj).a.H.url)));
                break;
            case 25:
                ((km8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((qo1) obj).run();
                break;
            case 27:
                iq8 iq8Var = (iq8) obj;
                boolean[] zArr = iq8Var.x;
                CharSequence[] charSequenceArr = iq8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    lq8 lq8Var = (lq8) view.getParent();
                    kg9 J = iq8Var.c.J(lq8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i3 = b - iq8Var.r0;
                        if (iq8Var.M && i3 < iq8Var.y) {
                            int i4 = -iq8Var.S;
                            iq8Var.S = i4;
                            nm.F3(i4, lq8Var, null);
                            oy0.H.a();
                            break;
                        } else {
                            iq8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = iq8Var.H - 1;
                            iq8Var.H = i6;
                            if (iq8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = iq8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                iq8Var.r = iArr;
                            }
                            if (iq8Var.H == charSequenceArr.length - 1) {
                                iq8Var.b.i((iq8Var.r0 + charSequenceArr.length) - 1);
                            }
                            kg9 N = iq8Var.c.N(b - 1);
                            EditTextBoldCursor textView = lq8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof lq8) {
                                    ((lq8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    iq8Var.s0();
                                    iq8Var.D0();
                                    enbVar = iq8Var.U;
                                    if (enbVar != null) {
                                        enbVar.f();
                                        iq8Var.U.setDelegate(null);
                                    }
                                    iq8Var.b.g(iq8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                nm.x1(textView);
                                iq8Var.u0(true);
                            } else if (iq8Var.F0) {
                                iq8Var.u0(true);
                            }
                            textView.clearFocus();
                            iq8Var.s0();
                            iq8Var.D0();
                            enbVar = iq8Var.U;
                            if (enbVar != null) {
                            }
                            iq8Var.b.g(iq8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((vq8) obj).b(true);
                break;
            default:
                ((vq8) ((ap0) obj).c).b(true);
                break;
        }
    }
}
