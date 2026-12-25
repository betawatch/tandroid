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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw6(Object obj, byte b) {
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
        cyb cybVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ww6 ww6Var = (ww6) obj;
                ww6Var.P.c(ww6Var, true);
                break;
            case 1:
                final kx6 kx6Var = (kx6) obj;
                nx6 nx6Var = kx6Var.O;
                if (kx6Var.n != null) {
                    View view2 = nx6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        d76 I = d76.I((ViewGroup) view2, null, kx6Var);
                        if (kx6Var.n.revoked) {
                            String M0 = uo6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: hx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final kx6 kx6Var2 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = kx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = uo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = uo6.M0(2131751456, null);
                                            alertDialog$Builder.j(uo6.M0(2131751521, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b7 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    kx6 kx6Var3 = kx6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            kx6Var3.O.q0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            kx6Var3.O.l0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            kx6 kx6Var3 = kx6Var;
                                            try {
                                                if (kx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kx6Var3.n.link));
                                                    b61.j(kx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            kx6 kx6Var4 = kx6Var;
                                            nx6 nx6Var2 = kx6Var4.O;
                                            try {
                                                if (kx6Var4.n.link != null) {
                                                    Context context = kx6Var4.getContext();
                                                    String str = kx6Var4.n.link;
                                                    nx6Var2.showDialog(new jx6(kx6Var4, context, str, str, nx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                rk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            kx6 kx6Var5 = kx6Var;
                                            nx6 nx6Var3 = kx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kx6Var5.n;
                                            aj6 aj6Var = new aj6(1, nx6Var3.n);
                                            aj6Var.W = nx6Var3.w0;
                                            aj6Var.k0(tL_chatInviteExported2);
                                            nx6Var3.presentFragment(aj6Var);
                                            break;
                                        default:
                                            final kx6 kx6Var6 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = kx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = uo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(uo6.M0(2131745585, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    kx6 kx6Var32 = kx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = uo6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: hx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final kx6 kx6Var2 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = kx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = uo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = uo6.M0(2131751456, null);
                                            alertDialog$Builder.j(uo6.M0(2131751521, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    kx6 kx6Var32 = kx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            kx6 kx6Var3 = kx6Var;
                                            try {
                                                if (kx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kx6Var3.n.link));
                                                    b61.j(kx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            kx6 kx6Var4 = kx6Var;
                                            nx6 nx6Var2 = kx6Var4.O;
                                            try {
                                                if (kx6Var4.n.link != null) {
                                                    Context context = kx6Var4.getContext();
                                                    String str = kx6Var4.n.link;
                                                    nx6Var2.showDialog(new jx6(kx6Var4, context, str, str, nx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                rk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            kx6 kx6Var5 = kx6Var;
                                            nx6 nx6Var3 = kx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kx6Var5.n;
                                            aj6 aj6Var = new aj6(1, nx6Var3.n);
                                            aj6Var.W = nx6Var3.w0;
                                            aj6Var.k0(tL_chatInviteExported2);
                                            nx6Var3.presentFragment(aj6Var);
                                            break;
                                        default:
                                            final kx6 kx6Var6 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = kx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = uo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(uo6.M0(2131745585, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    kx6 kx6Var32 = kx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, uo6.M0(2131745014, null), new Runnable() { // from class: hx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final kx6 kx6Var2 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = kx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = uo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = uo6.M0(2131751456, null);
                                            alertDialog$Builder.j(uo6.M0(2131751521, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    kx6 kx6Var32 = kx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            kx6 kx6Var3 = kx6Var;
                                            try {
                                                if (kx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kx6Var3.n.link));
                                                    b61.j(kx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            kx6 kx6Var4 = kx6Var;
                                            nx6 nx6Var2 = kx6Var4.O;
                                            try {
                                                if (kx6Var4.n.link != null) {
                                                    Context context = kx6Var4.getContext();
                                                    String str = kx6Var4.n.link;
                                                    nx6Var2.showDialog(new jx6(kx6Var4, context, str, str, nx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                rk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            kx6 kx6Var5 = kx6Var;
                                            nx6 nx6Var3 = kx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kx6Var5.n;
                                            aj6 aj6Var = new aj6(1, nx6Var3.n);
                                            aj6Var.W = nx6Var3.w0;
                                            aj6Var.k0(tL_chatInviteExported2);
                                            nx6Var3.presentFragment(aj6Var);
                                            break;
                                        default:
                                            final kx6 kx6Var6 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = kx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = uo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(uo6.M0(2131745585, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    kx6 kx6Var32 = kx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, uo6.M0(2131751200, null), new Runnable() { // from class: hx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final kx6 kx6Var2 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = kx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = uo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = uo6.M0(2131751456, null);
                                            alertDialog$Builder.j(uo6.M0(2131751521, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    kx6 kx6Var32 = kx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            kx6 kx6Var3 = kx6Var;
                                            try {
                                                if (kx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kx6Var3.n.link));
                                                    b61.j(kx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            kx6 kx6Var4 = kx6Var;
                                            nx6 nx6Var2 = kx6Var4.O;
                                            try {
                                                if (kx6Var4.n.link != null) {
                                                    Context context = kx6Var4.getContext();
                                                    String str = kx6Var4.n.link;
                                                    nx6Var2.showDialog(new jx6(kx6Var4, context, str, str, nx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                rk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            kx6 kx6Var5 = kx6Var;
                                            nx6 nx6Var3 = kx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kx6Var5.n;
                                            aj6 aj6Var = new aj6(1, nx6Var3.n);
                                            aj6Var.W = nx6Var3.w0;
                                            aj6Var.k0(tL_chatInviteExported2);
                                            nx6Var3.presentFragment(aj6Var);
                                            break;
                                        default:
                                            final kx6 kx6Var6 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = kx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = uo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(uo6.M0(2131745585, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    kx6 kx6Var32 = kx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !kx6Var.n.permanent && nx6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: hx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final kx6 kx6Var2 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = kx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = uo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = uo6.M0(2131751456, null);
                                            alertDialog$Builder.j(uo6.M0(2131751521, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    kx6 kx6Var32 = kx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            kx6 kx6Var3 = kx6Var;
                                            try {
                                                if (kx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kx6Var3.n.link));
                                                    b61.j(kx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            kx6 kx6Var4 = kx6Var;
                                            nx6 nx6Var2 = kx6Var4.O;
                                            try {
                                                if (kx6Var4.n.link != null) {
                                                    Context context = kx6Var4.getContext();
                                                    String str = kx6Var4.n.link;
                                                    nx6Var2.showDialog(new jx6(kx6Var4, context, str, str, nx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                rk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            kx6 kx6Var5 = kx6Var;
                                            nx6 nx6Var3 = kx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kx6Var5.n;
                                            aj6 aj6Var = new aj6(1, nx6Var3.n);
                                            aj6Var.W = nx6Var3.w0;
                                            aj6Var.k0(tL_chatInviteExported2);
                                            nx6Var3.presentFragment(aj6Var);
                                            break;
                                        default:
                                            final kx6 kx6Var6 = kx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = kx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = uo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(uo6.M0(2131745585, null), new we() { // from class: ix6
                                                @Override // we
                                                public final void y(ef efVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    kx6 kx6Var32 = kx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            kx6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            kx6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            k09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, uo6.M0(2131745584, null), nx6Var.t0, true);
                        }
                        I.Z(nx6Var.b.c1(kx6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((k77) obj).dismiss();
                break;
            case 3:
                ui7 ui7Var = (ui7) obj;
                ui7.b(ui7Var.getContext(), ui7Var.a, ui7Var.n, false, ui7Var.y, new r17(ui7Var, (byte) 10), ui7Var.c);
                break;
            case 4:
                bk7 bk7Var = (bk7) obj;
                long j = bk7Var.b;
                if (!bk7Var.n.I4()) {
                    if (bk7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) bk7Var.getParentLayout().getFragmentStack().get(bk7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof wx1) && ((wx1) eVar).e.id == j) {
                            bk7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle j2 = jz6.j(j, "chat_id");
                    j2.putInt("message_id", bk7Var.c);
                    j2.putBoolean("need_remove_previous_same_chat_activity", false);
                    bk7Var.presentFragment(new wx1(j2));
                    break;
                }
                break;
            case 5:
                ((ek7) obj).dismiss();
                break;
            case 6:
                ((n18) obj).r0();
                break;
            case 7:
                ((a4c) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((ea8) obj).onBackPressed();
                break;
            case 9:
                ((tf5) obj).run();
                break;
            case 10:
                Pattern pattern = el.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = uo6.M0(2131750511, null);
                alertDialog$Builder.a.X = uo6.M0(2131750510, null);
                alertDialog$Builder.j(uo6.M0(2131751964, null), null);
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
                me8 me8Var = (me8) obj;
                if (!me8Var.a.getAnimatedDrawable().m0) {
                    me8Var.a.getAnimatedDrawable().J(0, false, false);
                    me8Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).l0(view);
                break;
            case 14:
                sg8 sg8Var = (sg8) obj;
                if (!sg8Var.N) {
                    int i2 = sg8Var.Q;
                    if ((i2 != 4 || sg8Var.P != 2) && i2 != 0) {
                        sg8Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + sg8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + sg8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + sg8Var.O);
                            sg8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            el.r0(sg8Var.U, null, uo6.M0(2131747768, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((nvb) obj).S();
                break;
            case 16:
                ((rm8) obj).dismiss();
                break;
            case 17:
                rn8 rn8Var = (rn8) obj;
                wx1 wx1Var = rn8Var.L;
                if (wx1Var != null && wx1Var.c8()) {
                    el.J(rn8Var.getParentActivity(), wx1Var.a(), new nn8(rn8Var, b4));
                    break;
                } else {
                    rn8Var.h0(rn8Var.b, rn8Var.c, true, 0);
                    rn8Var.finishFragment();
                    break;
                }
            case 18:
                go8 go8Var = (go8) obj;
                go8Var.d = go8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                go8Var.b(true);
                go8Var.c.onClick(go8Var);
                break;
            case 19:
                go8 go8Var2 = (go8) view;
                int intValue = ((Integer) go8Var2.getTag()).intValue();
                xo8 xo8Var = (xo8) ((ra2) obj).e;
                if (intValue == xo8Var.H) {
                    xo8Var.R = go8Var2.getCurrentColor();
                } else {
                    xo8Var.S = go8Var2.getCurrentColor();
                }
                io4 io4Var = xo8Var.p0;
                if (io4Var != null) {
                    io4Var.b(false, false, false);
                }
                xo8Var.d();
                break;
            case 20:
                gp8 gp8Var = (gp8) obj;
                wx1 wx1Var2 = gp8Var.Y;
                if (wx1Var2 != null && wx1Var2.c8()) {
                    el.J(gp8Var.getParentActivity(), wx1Var2.a(), new yo8(gp8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    gp8Var.q0(0, true);
                    break;
                }
                break;
            case 21:
                jp8 jp8Var = (jp8) obj;
                ip8 ip8Var = jp8Var.d;
                if (ip8Var != null) {
                    ((rn8) ((ra2) ((dc8) ip8Var).b).e).g0(jp8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                rs8 rs8Var = (rs8) obj;
                if (rs8Var != null) {
                    rs8Var.z(0, cn.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((ra2) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                ct8 ct8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = ct8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.P2();
                        break;
                    }
                } else {
                    int D = ct8Var.D(indexOf, photoViewer.l0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((nt8) obj).a.H.url)));
                break;
            case 25:
                ((yt8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((fq1) obj).run();
                break;
            case 27:
                xx8 xx8Var = (xx8) obj;
                boolean[] zArr = xx8Var.x;
                CharSequence[] charSequenceArr = xx8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    ay8 ay8Var = (ay8) view.getParent();
                    vo9 J = xx8Var.c.J(ay8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i3 = b - xx8Var.r0;
                        if (xx8Var.M && i3 < xx8Var.y) {
                            int i4 = -xx8Var.S;
                            xx8Var.S = i4;
                            cn.E3(i4, ay8Var, null);
                            sz0.H.a();
                            break;
                        } else {
                            xx8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = xx8Var.H - 1;
                            xx8Var.H = i6;
                            if (xx8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = xx8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                xx8Var.r = iArr;
                            }
                            if (xx8Var.H == charSequenceArr.length - 1) {
                                xx8Var.b.i((xx8Var.r0 + charSequenceArr.length) - 1);
                            }
                            vo9 N = xx8Var.c.N(b - 1);
                            EditTextBoldCursor textView = ay8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof ay8) {
                                    ((ay8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    xx8Var.r0();
                                    xx8Var.D0();
                                    cybVar = xx8Var.U;
                                    if (cybVar != null) {
                                        cybVar.f();
                                        xx8Var.U.setDelegate(null);
                                    }
                                    xx8Var.b.g(xx8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                cn.x1(textView);
                                xx8Var.t0(true);
                            } else if (xx8Var.F0) {
                                xx8Var.t0(true);
                            }
                            textView.clearFocus();
                            xx8Var.r0();
                            xx8Var.D0();
                            cybVar = xx8Var.U;
                            if (cybVar != null) {
                            }
                            xx8Var.b.g(xx8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((ky8) obj).b(true);
                break;
            default:
                ((ky8) ((zp0) obj).c).b(true);
                break;
        }
    }
}
