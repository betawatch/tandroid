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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nw6(Object obj, byte b) {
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
        vxb vxbVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                qw6 qw6Var = (qw6) obj;
                qw6Var.P.c(qw6Var, true);
                break;
            case 1:
                final ex6 ex6Var = (ex6) obj;
                hx6 hx6Var = ex6Var.O;
                if (ex6Var.n != null) {
                    View view2 = hx6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        w66 I = w66.I((ViewGroup) view2, null, ex6Var);
                        if (ex6Var.n.revoked) {
                            String M0 = oo6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: bx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final ex6 ex6Var2 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ex6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ex6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = oo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = oo6.M0(2131751456, null);
                                            alertDialog$Builder.j(oo6.M0(2131751521, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b7 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    ex6 ex6Var3 = ex6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            ex6Var3.O.r0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            ex6Var3.O.m0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            ex6 ex6Var3 = ex6Var;
                                            try {
                                                if (ex6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ex6Var3.n.link));
                                                    w51.j(ex6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ex6 ex6Var4 = ex6Var;
                                            hx6 hx6Var2 = ex6Var4.O;
                                            try {
                                                if (ex6Var4.n.link != null) {
                                                    Context context = ex6Var4.getContext();
                                                    String str = ex6Var4.n.link;
                                                    hx6Var2.showDialog(new dx6(ex6Var4, context, str, str, hx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ex6 ex6Var5 = ex6Var;
                                            hx6 hx6Var3 = ex6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ex6Var5.n;
                                            ui6 ui6Var = new ui6(1, hx6Var3.n);
                                            ui6Var.W = hx6Var3.w0;
                                            ui6Var.l0(tL_chatInviteExported2);
                                            hx6Var3.presentFragment(ui6Var);
                                            break;
                                        default:
                                            final ex6 ex6Var6 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ex6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ex6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = oo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = oo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(oo6.M0(2131745585, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ex6 ex6Var32 = ex6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = oo6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: bx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final ex6 ex6Var2 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ex6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ex6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = oo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = oo6.M0(2131751456, null);
                                            alertDialog$Builder.j(oo6.M0(2131751521, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ex6 ex6Var32 = ex6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            ex6 ex6Var3 = ex6Var;
                                            try {
                                                if (ex6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ex6Var3.n.link));
                                                    w51.j(ex6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ex6 ex6Var4 = ex6Var;
                                            hx6 hx6Var2 = ex6Var4.O;
                                            try {
                                                if (ex6Var4.n.link != null) {
                                                    Context context = ex6Var4.getContext();
                                                    String str = ex6Var4.n.link;
                                                    hx6Var2.showDialog(new dx6(ex6Var4, context, str, str, hx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ex6 ex6Var5 = ex6Var;
                                            hx6 hx6Var3 = ex6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ex6Var5.n;
                                            ui6 ui6Var = new ui6(1, hx6Var3.n);
                                            ui6Var.W = hx6Var3.w0;
                                            ui6Var.l0(tL_chatInviteExported2);
                                            hx6Var3.presentFragment(ui6Var);
                                            break;
                                        default:
                                            final ex6 ex6Var6 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ex6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ex6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = oo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = oo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(oo6.M0(2131745585, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ex6 ex6Var32 = ex6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, oo6.M0(2131745014, null), new Runnable() { // from class: bx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final ex6 ex6Var2 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ex6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ex6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = oo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = oo6.M0(2131751456, null);
                                            alertDialog$Builder.j(oo6.M0(2131751521, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ex6 ex6Var32 = ex6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            ex6 ex6Var3 = ex6Var;
                                            try {
                                                if (ex6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ex6Var3.n.link));
                                                    w51.j(ex6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ex6 ex6Var4 = ex6Var;
                                            hx6 hx6Var2 = ex6Var4.O;
                                            try {
                                                if (ex6Var4.n.link != null) {
                                                    Context context = ex6Var4.getContext();
                                                    String str = ex6Var4.n.link;
                                                    hx6Var2.showDialog(new dx6(ex6Var4, context, str, str, hx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ex6 ex6Var5 = ex6Var;
                                            hx6 hx6Var3 = ex6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ex6Var5.n;
                                            ui6 ui6Var = new ui6(1, hx6Var3.n);
                                            ui6Var.W = hx6Var3.w0;
                                            ui6Var.l0(tL_chatInviteExported2);
                                            hx6Var3.presentFragment(ui6Var);
                                            break;
                                        default:
                                            final ex6 ex6Var6 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ex6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ex6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = oo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = oo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(oo6.M0(2131745585, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ex6 ex6Var32 = ex6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, oo6.M0(2131751200, null), new Runnable() { // from class: bx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final ex6 ex6Var2 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ex6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ex6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = oo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = oo6.M0(2131751456, null);
                                            alertDialog$Builder.j(oo6.M0(2131751521, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ex6 ex6Var32 = ex6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            ex6 ex6Var3 = ex6Var;
                                            try {
                                                if (ex6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ex6Var3.n.link));
                                                    w51.j(ex6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ex6 ex6Var4 = ex6Var;
                                            hx6 hx6Var2 = ex6Var4.O;
                                            try {
                                                if (ex6Var4.n.link != null) {
                                                    Context context = ex6Var4.getContext();
                                                    String str = ex6Var4.n.link;
                                                    hx6Var2.showDialog(new dx6(ex6Var4, context, str, str, hx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ex6 ex6Var5 = ex6Var;
                                            hx6 hx6Var3 = ex6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ex6Var5.n;
                                            ui6 ui6Var = new ui6(1, hx6Var3.n);
                                            ui6Var.W = hx6Var3.w0;
                                            ui6Var.l0(tL_chatInviteExported2);
                                            hx6Var3.presentFragment(ui6Var);
                                            break;
                                        default:
                                            final ex6 ex6Var6 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ex6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ex6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = oo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = oo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(oo6.M0(2131745585, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ex6 ex6Var32 = ex6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !ex6Var.n.permanent && hx6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: bx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final ex6 ex6Var2 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ex6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ex6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = oo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = oo6.M0(2131751456, null);
                                            alertDialog$Builder.j(oo6.M0(2131751521, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ex6 ex6Var32 = ex6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            ex6 ex6Var3 = ex6Var;
                                            try {
                                                if (ex6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ex6Var3.n.link));
                                                    w51.j(ex6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ex6 ex6Var4 = ex6Var;
                                            hx6 hx6Var2 = ex6Var4.O;
                                            try {
                                                if (ex6Var4.n.link != null) {
                                                    Context context = ex6Var4.getContext();
                                                    String str = ex6Var4.n.link;
                                                    hx6Var2.showDialog(new dx6(ex6Var4, context, str, str, hx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ex6 ex6Var5 = ex6Var;
                                            hx6 hx6Var3 = ex6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ex6Var5.n;
                                            ui6 ui6Var = new ui6(1, hx6Var3.n);
                                            ui6Var.W = hx6Var3.w0;
                                            ui6Var.l0(tL_chatInviteExported2);
                                            hx6Var3.presentFragment(ui6Var);
                                            break;
                                        default:
                                            final ex6 ex6Var6 = ex6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ex6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ex6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = oo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = oo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(oo6.M0(2131745585, null), new ve() { // from class: cx6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ex6 ex6Var32 = ex6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            ex6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ex6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g09.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, oo6.M0(2131745584, null), hx6Var.t0, true);
                        }
                        I.Z(hx6Var.b.c1(ex6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((e77) obj).dismiss();
                break;
            case 3:
                li7 li7Var = (li7) obj;
                li7.b(li7Var.getContext(), li7Var.a, li7Var.n, false, li7Var.y, new o47(li7Var, (byte) 8), li7Var.c);
                break;
            case 4:
                sj7 sj7Var = (sj7) obj;
                long j = sj7Var.b;
                if (!sj7Var.n.I4()) {
                    if (sj7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) sj7Var.getParentLayout().getFragmentStack().get(sj7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof qx1) && ((qx1) eVar).e.id == j) {
                            sj7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle j2 = cz6.j(j, "chat_id");
                    j2.putInt("message_id", sj7Var.c);
                    j2.putBoolean("need_remove_previous_same_chat_activity", false);
                    sj7Var.presentFragment(new qx1(j2));
                    break;
                }
                break;
            case 5:
                ((vj7) obj).dismiss();
                break;
            case 6:
                ((i18) obj).s0();
                break;
            case 7:
                ((cnd) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((z98) obj).onBackPressed();
                break;
            case 9:
                ((nf5) obj).run();
                break;
            case 10:
                Pattern pattern = dl.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = oo6.M0(2131750511, null);
                alertDialog$Builder.a.X = oo6.M0(2131750510, null);
                alertDialog$Builder.j(oo6.M0(2131751964, null), null);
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
                he8 he8Var = (he8) obj;
                if (!he8Var.a.getAnimatedDrawable().m0) {
                    he8Var.a.getAnimatedDrawable().J(0, false, false);
                    he8Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).m0(view);
                break;
            case 14:
                ng8 ng8Var = (ng8) obj;
                if (!ng8Var.N) {
                    int i2 = ng8Var.Q;
                    if ((i2 != 4 || ng8Var.P != 2) && i2 != 0) {
                        ng8Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + ng8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + ng8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + ng8Var.O);
                            ng8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dl.r0(ng8Var.U, null, oo6.M0(2131747768, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((gvb) obj).S();
                break;
            case 16:
                ((nm8) obj).dismiss();
                break;
            case 17:
                nn8 nn8Var = (nn8) obj;
                qx1 qx1Var = nn8Var.L;
                if (qx1Var != null && qx1Var.f8()) {
                    dl.J(nn8Var.getParentActivity(), qx1Var.a(), new jn8(nn8Var, b4));
                    break;
                } else {
                    nn8Var.i0(nn8Var.b, nn8Var.c, true, 0);
                    nn8Var.finishFragment();
                    break;
                }
            case 18:
                co8 co8Var = (co8) obj;
                co8Var.d = co8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                co8Var.b(true);
                co8Var.c.onClick(co8Var);
                break;
            case 19:
                co8 co8Var2 = (co8) view;
                int intValue = ((Integer) co8Var2.getTag()).intValue();
                so8 so8Var = (so8) ((la2) obj).e;
                if (intValue == so8Var.H) {
                    so8Var.R = co8Var2.getCurrentColor();
                } else {
                    so8Var.S = co8Var2.getCurrentColor();
                }
                co4 co4Var = so8Var.p0;
                if (co4Var != null) {
                    co4Var.b(false, false, false);
                }
                so8Var.d();
                break;
            case 20:
                bp8 bp8Var = (bp8) obj;
                qx1 qx1Var2 = bp8Var.Y;
                if (qx1Var2 != null && qx1Var2.f8()) {
                    dl.J(bp8Var.getParentActivity(), qx1Var2.a(), new to8(bp8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    bp8Var.r0(0, true);
                    break;
                }
                break;
            case 21:
                ep8 ep8Var = (ep8) obj;
                dp8 dp8Var = ep8Var.d;
                if (dp8Var != null) {
                    ((nn8) ((la2) ((yb8) dp8Var).b).e).h0(ep8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                ns8 ns8Var = (ns8) obj;
                if (ns8Var != null) {
                    ns8Var.z(0, an.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((la2) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                ys8 ys8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = ys8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.P2();
                        break;
                    }
                } else {
                    int D = ys8Var.D(indexOf, photoViewer.m0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((jt8) obj).a.H.url)));
                break;
            case 25:
                ((ut8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((aq1) obj).run();
                break;
            case 27:
                sx8 sx8Var = (sx8) obj;
                boolean[] zArr = sx8Var.x;
                CharSequence[] charSequenceArr = sx8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    vx8 vx8Var = (vx8) view.getParent();
                    qo9 J = sx8Var.c.J(vx8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i3 = b - sx8Var.r0;
                        if (sx8Var.M && i3 < sx8Var.y) {
                            int i4 = -sx8Var.S;
                            sx8Var.S = i4;
                            an.F3(i4, vx8Var, null);
                            oz0.H.a();
                            break;
                        } else {
                            sx8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = sx8Var.H - 1;
                            sx8Var.H = i6;
                            if (sx8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = sx8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                sx8Var.r = iArr;
                            }
                            if (sx8Var.H == charSequenceArr.length - 1) {
                                sx8Var.b.i((sx8Var.r0 + charSequenceArr.length) - 1);
                            }
                            qo9 N = sx8Var.c.N(b - 1);
                            EditTextBoldCursor textView = vx8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof vx8) {
                                    ((vx8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    sx8Var.s0();
                                    sx8Var.D0();
                                    vxbVar = sx8Var.U;
                                    if (vxbVar != null) {
                                        vxbVar.f();
                                        sx8Var.U.setDelegate(null);
                                    }
                                    sx8Var.b.g(sx8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                an.x1(textView);
                                sx8Var.u0(true);
                            } else if (sx8Var.F0) {
                                sx8Var.u0(true);
                            }
                            textView.clearFocus();
                            sx8Var.s0();
                            sx8Var.D0();
                            vxbVar = sx8Var.U;
                            if (vxbVar != null) {
                            }
                            sx8Var.b.g(sx8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((fy8) obj).b(true);
                break;
            default:
                ((fy8) ((wp0) obj).c).b(true);
                break;
        }
    }
}
