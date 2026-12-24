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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        izb izbVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                final nx6 nx6Var = (nx6) obj;
                qx6 qx6Var = nx6Var.O;
                if (nx6Var.n != null) {
                    View view2 = qx6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        g76 I = g76.I((ViewGroup) view2, null, nx6Var);
                        if (nx6Var.n.revoked) {
                            String M0 = xo6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: kx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final nx6 nx6Var2 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = nx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = xo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = xo6.M0(2131751456, null);
                                            alertDialog$Builder.j(xo6.M0(2131751521, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b7 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    nx6 nx6Var3 = nx6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            nx6Var3.O.q0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            nx6Var3.O.l0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            nx6 nx6Var3 = nx6Var;
                                            try {
                                                if (nx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx6Var3.n.link));
                                                    d61.j(nx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            nx6 nx6Var4 = nx6Var;
                                            qx6 qx6Var2 = nx6Var4.O;
                                            try {
                                                if (nx6Var4.n.link != null) {
                                                    Context context = nx6Var4.getContext();
                                                    String str = nx6Var4.n.link;
                                                    qx6Var2.showDialog(new mx6(nx6Var4, context, str, str, qx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            nx6 nx6Var5 = nx6Var;
                                            qx6 qx6Var3 = nx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = nx6Var5.n;
                                            cj6 cj6Var = new cj6(1, qx6Var3.n);
                                            cj6Var.W = qx6Var3.w0;
                                            cj6Var.k0(tL_chatInviteExported2);
                                            qx6Var3.presentFragment(cj6Var);
                                            break;
                                        default:
                                            final nx6 nx6Var6 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = nx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = xo6.M0(2131745584, null);
                                            alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(xo6.M0(2131745582, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    nx6 nx6Var32 = nx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = xo6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: kx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final nx6 nx6Var2 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = nx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = xo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = xo6.M0(2131751456, null);
                                            alertDialog$Builder.j(xo6.M0(2131751521, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    nx6 nx6Var32 = nx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            nx6 nx6Var3 = nx6Var;
                                            try {
                                                if (nx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx6Var3.n.link));
                                                    d61.j(nx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            nx6 nx6Var4 = nx6Var;
                                            qx6 qx6Var2 = nx6Var4.O;
                                            try {
                                                if (nx6Var4.n.link != null) {
                                                    Context context = nx6Var4.getContext();
                                                    String str = nx6Var4.n.link;
                                                    qx6Var2.showDialog(new mx6(nx6Var4, context, str, str, qx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            nx6 nx6Var5 = nx6Var;
                                            qx6 qx6Var3 = nx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = nx6Var5.n;
                                            cj6 cj6Var = new cj6(1, qx6Var3.n);
                                            cj6Var.W = qx6Var3.w0;
                                            cj6Var.k0(tL_chatInviteExported2);
                                            qx6Var3.presentFragment(cj6Var);
                                            break;
                                        default:
                                            final nx6 nx6Var6 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = nx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = xo6.M0(2131745584, null);
                                            alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(xo6.M0(2131745582, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    nx6 nx6Var32 = nx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, xo6.M0(2131745011, null), new Runnable() { // from class: kx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final nx6 nx6Var2 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = nx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = xo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = xo6.M0(2131751456, null);
                                            alertDialog$Builder.j(xo6.M0(2131751521, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    nx6 nx6Var32 = nx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            nx6 nx6Var3 = nx6Var;
                                            try {
                                                if (nx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx6Var3.n.link));
                                                    d61.j(nx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            nx6 nx6Var4 = nx6Var;
                                            qx6 qx6Var2 = nx6Var4.O;
                                            try {
                                                if (nx6Var4.n.link != null) {
                                                    Context context = nx6Var4.getContext();
                                                    String str = nx6Var4.n.link;
                                                    qx6Var2.showDialog(new mx6(nx6Var4, context, str, str, qx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            nx6 nx6Var5 = nx6Var;
                                            qx6 qx6Var3 = nx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = nx6Var5.n;
                                            cj6 cj6Var = new cj6(1, qx6Var3.n);
                                            cj6Var.W = qx6Var3.w0;
                                            cj6Var.k0(tL_chatInviteExported2);
                                            qx6Var3.presentFragment(cj6Var);
                                            break;
                                        default:
                                            final nx6 nx6Var6 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = nx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = xo6.M0(2131745584, null);
                                            alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(xo6.M0(2131745582, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    nx6 nx6Var32 = nx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, xo6.M0(2131751200, null), new Runnable() { // from class: kx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final nx6 nx6Var2 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = nx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = xo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = xo6.M0(2131751456, null);
                                            alertDialog$Builder.j(xo6.M0(2131751521, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    nx6 nx6Var32 = nx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            nx6 nx6Var3 = nx6Var;
                                            try {
                                                if (nx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx6Var3.n.link));
                                                    d61.j(nx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            nx6 nx6Var4 = nx6Var;
                                            qx6 qx6Var2 = nx6Var4.O;
                                            try {
                                                if (nx6Var4.n.link != null) {
                                                    Context context = nx6Var4.getContext();
                                                    String str = nx6Var4.n.link;
                                                    qx6Var2.showDialog(new mx6(nx6Var4, context, str, str, qx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            nx6 nx6Var5 = nx6Var;
                                            qx6 qx6Var3 = nx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = nx6Var5.n;
                                            cj6 cj6Var = new cj6(1, qx6Var3.n);
                                            cj6Var.W = qx6Var3.w0;
                                            cj6Var.k0(tL_chatInviteExported2);
                                            qx6Var3.presentFragment(cj6Var);
                                            break;
                                        default:
                                            final nx6 nx6Var6 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = nx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = xo6.M0(2131745584, null);
                                            alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(xo6.M0(2131745582, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    nx6 nx6Var32 = nx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !nx6Var.n.permanent && qx6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: kx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final nx6 nx6Var2 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = nx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = xo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = xo6.M0(2131751456, null);
                                            alertDialog$Builder.j(xo6.M0(2131751521, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    nx6 nx6Var32 = nx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            nx6 nx6Var3 = nx6Var;
                                            try {
                                                if (nx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx6Var3.n.link));
                                                    d61.j(nx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            nx6 nx6Var4 = nx6Var;
                                            qx6 qx6Var2 = nx6Var4.O;
                                            try {
                                                if (nx6Var4.n.link != null) {
                                                    Context context = nx6Var4.getContext();
                                                    String str = nx6Var4.n.link;
                                                    qx6Var2.showDialog(new mx6(nx6Var4, context, str, str, qx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                tk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            nx6 nx6Var5 = nx6Var;
                                            qx6 qx6Var3 = nx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = nx6Var5.n;
                                            cj6 cj6Var = new cj6(1, qx6Var3.n);
                                            cj6Var.W = qx6Var3.w0;
                                            cj6Var.k0(tL_chatInviteExported2);
                                            qx6Var3.presentFragment(cj6Var);
                                            break;
                                        default:
                                            final nx6 nx6Var6 = nx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = nx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = xo6.M0(2131745584, null);
                                            alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(xo6.M0(2131745582, null), new we() { // from class: lx6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    nx6 nx6Var32 = nx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            nx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            nx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            j19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, xo6.M0(2131745581, null), qx6Var.t0, true);
                        }
                        I.Z(qx6Var.b.c1(nx6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 1:
                ((z77) obj).dismiss();
                break;
            case 2:
                ij7 ij7Var = (ij7) obj;
                ij7.b(ij7Var.getContext(), ij7Var.a, ij7Var.n, false, ij7Var.y, new j57(ij7Var, (byte) 8), ij7Var.c);
                break;
            case 3:
                qk7 qk7Var = (qk7) obj;
                long j = qk7Var.b;
                if (!qk7Var.n.I4()) {
                    if (qk7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) qk7Var.getParentLayout().getFragmentStack().get(qk7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof yx1) && ((yx1) eVar).e.id == j) {
                            qk7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle i2 = yz6.i(j, "chat_id");
                    i2.putInt("message_id", qk7Var.c);
                    i2.putBoolean("need_remove_previous_same_chat_activity", false);
                    qk7Var.presentFragment(new yx1(i2));
                    break;
                }
                break;
            case 4:
                ((tk7) obj).dismiss();
                break;
            case 5:
                ((b28) obj).r0();
                break;
            case 6:
                ((g5c) obj).setChecked(!r13.e.h);
                break;
            case 7:
                ((bb8) obj).onBackPressed();
                break;
            case 8:
                ((xf5) obj).run();
                break;
            case 9:
                Pattern pattern = el.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = xo6.M0(2131750511, null);
                alertDialog$Builder.a.X = xo6.M0(2131750510, null);
                alertDialog$Builder.j(xo6.M0(2131751964, null), null);
                alertDialog$Builder.a.show();
                break;
            case 10:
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
            case 11:
                mf8 mf8Var = (mf8) obj;
                if (!mf8Var.a.getAnimatedDrawable().m0) {
                    mf8Var.a.getAnimatedDrawable().J(0, false, false);
                    mf8Var.a.d();
                    break;
                }
                break;
            case 12:
                ((PasskeysActivity) obj).l0(view);
                break;
            case 13:
                sh8 sh8Var = (sh8) obj;
                if (!sh8Var.N) {
                    int i3 = sh8Var.Q;
                    if ((i3 != 4 || sh8Var.P != 2) && i3 != 0) {
                        sh8Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + sh8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + sh8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + sh8Var.O);
                            sh8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            el.r0(sh8Var.U, null, xo6.M0(2131747765, null), null);
                            return;
                        }
                    }
                }
                break;
            case 14:
                ((lwb) obj).S();
                break;
            case 15:
                ((rn8) obj).dismiss();
                break;
            case 16:
                ro8 ro8Var = (ro8) obj;
                yx1 yx1Var = ro8Var.L;
                if (yx1Var != null && yx1Var.b8()) {
                    el.J(ro8Var.getParentActivity(), yx1Var.a(), new no8(ro8Var, b4));
                    break;
                } else {
                    ro8Var.h0(ro8Var.b, ro8Var.c, true, 0);
                    ro8Var.finishFragment();
                    break;
                }
            case 17:
                gp8 gp8Var = (gp8) obj;
                gp8Var.d = gp8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                gp8Var.b(true);
                gp8Var.c.onClick(gp8Var);
                break;
            case 18:
                gp8 gp8Var2 = (gp8) view;
                int intValue = ((Integer) gp8Var2.getTag()).intValue();
                wp8 wp8Var = (wp8) ((ta2) obj).e;
                if (intValue == wp8Var.H) {
                    wp8Var.R = gp8Var2.getCurrentColor();
                } else {
                    wp8Var.S = gp8Var2.getCurrentColor();
                }
                ko4 ko4Var = wp8Var.p0;
                if (ko4Var != null) {
                    ko4Var.b(false, false, false);
                }
                wp8Var.d();
                break;
            case 19:
                gq8 gq8Var = (gq8) obj;
                yx1 yx1Var2 = gq8Var.Y;
                if (yx1Var2 != null && yx1Var2.b8()) {
                    el.J(gq8Var.getParentActivity(), yx1Var2.a(), new xp8(gq8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    gq8Var.q0(0, true);
                    break;
                }
                break;
            case 20:
                jq8 jq8Var = (jq8) obj;
                iq8 iq8Var = jq8Var.d;
                if (iq8Var != null) {
                    ((ro8) ((ta2) ((xc8) iq8Var).b).e).g0(jq8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 21:
                rt8 rt8Var = (rt8) obj;
                if (rt8Var != null) {
                    rt8Var.z(0, cn.M(64.0f), false);
                    break;
                }
                break;
            case 22:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((ta2) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                cu8 cu8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = cu8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.P2();
                        break;
                    }
                } else {
                    int D = cu8Var.D(indexOf, photoViewer.l0());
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
            case 23:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((nu8) obj).a.H.url)));
                break;
            case 24:
                ((yu8) obj).s.getSwipeBack().b(true);
                break;
            case 25:
                ((hq1) obj).run();
                break;
            case 26:
                xy8 xy8Var = (xy8) obj;
                boolean[] zArr = xy8Var.x;
                CharSequence[] charSequenceArr = xy8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    az8 az8Var = (az8) view.getParent();
                    vp9 J = xy8Var.c.J(az8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i4 = b - xy8Var.r0;
                        if (xy8Var.M && i4 < xy8Var.y) {
                            int i5 = -xy8Var.S;
                            xy8Var.S = i5;
                            cn.E3(i5, az8Var, null);
                            tz0.H.a();
                            break;
                        } else {
                            xy8Var.b.s(b);
                            int i6 = i4 + 1;
                            System.arraycopy(charSequenceArr, i6, charSequenceArr, i4, (charSequenceArr.length - 1) - i4);
                            System.arraycopy(zArr, i6, zArr, i4, (zArr.length - 1) - i4);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i7 = xy8Var.H - 1;
                            xy8Var.H = i7;
                            if (xy8Var.r != null) {
                                int[] iArr = new int[i7];
                                while (i < i7) {
                                    iArr[i] = xy8Var.r[i >= i4 ? i + 1 : i];
                                    i++;
                                }
                                xy8Var.r = iArr;
                            }
                            if (xy8Var.H == charSequenceArr.length - 1) {
                                xy8Var.b.i((xy8Var.r0 + charSequenceArr.length) - 1);
                            }
                            vp9 N = xy8Var.c.N(b - 1);
                            EditTextBoldCursor textView = az8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof az8) {
                                    ((az8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    xy8Var.r0();
                                    xy8Var.D0();
                                    izbVar = xy8Var.U;
                                    if (izbVar != null) {
                                        izbVar.f();
                                        xy8Var.U.setDelegate(null);
                                    }
                                    xy8Var.b.g(xy8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                cn.x1(textView);
                                xy8Var.t0(true);
                            } else if (xy8Var.F0) {
                                xy8Var.t0(true);
                            }
                            textView.clearFocus();
                            xy8Var.r0();
                            xy8Var.D0();
                            izbVar = xy8Var.U;
                            if (izbVar != null) {
                            }
                            xy8Var.b.g(xy8Var.t0);
                        }
                    }
                }
                break;
            case 27:
                ((kz8) obj).b(true);
                break;
            case 28:
                ((kz8) ((aq0) obj).c).b(true);
                break;
            default:
                rz8 rz8Var = (rz8) ((uz8) obj);
                wz8 wz8Var = rz8Var.e.s;
                vz8 vz8Var = (vz8) rz8Var.getTag(R.id.object_tag);
                if (vz8Var.b.size() > 15) {
                    boolean z = vz8Var.e;
                    vz8Var.e = !z;
                    if (!z) {
                        vz8Var.f = 10;
                    }
                    wz8Var.z0(rz8Var);
                    wz8Var.l1.X(true);
                    break;
                }
                break;
        }
    }
}
