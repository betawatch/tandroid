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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pw6(Object obj, byte b) {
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
        czb czbVar;
        byte b2 = this.a;
        final byte b3 = 4;
        final byte b4 = 3;
        final byte b5 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                sw6 sw6Var = (sw6) obj;
                sw6Var.P.c(sw6Var, true);
                break;
            case 1:
                final gx6 gx6Var = (gx6) obj;
                jx6 jx6Var = gx6Var.O;
                if (gx6Var.n != null) {
                    View view2 = jx6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        y66 I = y66.I((ViewGroup) view2, null, gx6Var);
                        if (gx6Var.n.revoked) {
                            String M0 = qo6.M0(2131751521, null);
                            final Object[] objArr = null == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M0, new Runnable() { // from class: dx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (objArr) {
                                        case 0:
                                            final gx6 gx6Var2 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = qo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = qo6.M0(2131751456, null);
                                            alertDialog$Builder.j(qo6.M0(2131751521, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b7 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    gx6 gx6Var3 = gx6Var2;
                                                    switch (b7) {
                                                        case 0:
                                                            gx6Var3.O.r0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            gx6Var3.O.m0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            gx6 gx6Var3 = gx6Var;
                                            try {
                                                if (gx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gx6Var3.n.link));
                                                    x51.j(gx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gx6 gx6Var4 = gx6Var;
                                            jx6 jx6Var2 = gx6Var4.O;
                                            try {
                                                if (gx6Var4.n.link != null) {
                                                    Context context = gx6Var4.getContext();
                                                    String str = gx6Var4.n.link;
                                                    jx6Var2.showDialog(new fx6(gx6Var4, context, str, str, jx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gx6 gx6Var5 = gx6Var;
                                            jx6 jx6Var3 = gx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gx6Var5.n;
                                            wi6 wi6Var = new wi6(1, jx6Var3.n);
                                            wi6Var.W = jx6Var3.w0;
                                            wi6Var.l0(tL_chatInviteExported2);
                                            jx6Var3.presentFragment(wi6Var);
                                            break;
                                        default:
                                            final gx6 gx6Var6 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = qo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(qo6.M0(2131745585, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gx6 gx6Var32 = gx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M02 = qo6.M0(2131751685, null);
                            final char c = 1 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M02, new Runnable() { // from class: dx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (c) {
                                        case 0:
                                            final gx6 gx6Var2 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = qo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = qo6.M0(2131751456, null);
                                            alertDialog$Builder.j(qo6.M0(2131751521, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gx6 gx6Var32 = gx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            gx6 gx6Var3 = gx6Var;
                                            try {
                                                if (gx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gx6Var3.n.link));
                                                    x51.j(gx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gx6 gx6Var4 = gx6Var;
                                            jx6 jx6Var2 = gx6Var4.O;
                                            try {
                                                if (gx6Var4.n.link != null) {
                                                    Context context = gx6Var4.getContext();
                                                    String str = gx6Var4.n.link;
                                                    jx6Var2.showDialog(new fx6(gx6Var4, context, str, str, jx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gx6 gx6Var5 = gx6Var;
                                            jx6 jx6Var3 = gx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gx6Var5.n;
                                            wi6 wi6Var = new wi6(1, jx6Var3.n);
                                            wi6Var.W = jx6Var3.w0;
                                            wi6Var.l0(tL_chatInviteExported2);
                                            jx6Var3.presentFragment(wi6Var);
                                            break;
                                        default:
                                            final gx6 gx6Var6 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = qo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(qo6.M0(2131745585, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gx6 gx6Var32 = gx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, qo6.M0(2131745014, null), new Runnable() { // from class: dx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b5) {
                                        case 0:
                                            final gx6 gx6Var2 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = qo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = qo6.M0(2131751456, null);
                                            alertDialog$Builder.j(qo6.M0(2131751521, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gx6 gx6Var32 = gx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            gx6 gx6Var3 = gx6Var;
                                            try {
                                                if (gx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gx6Var3.n.link));
                                                    x51.j(gx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gx6 gx6Var4 = gx6Var;
                                            jx6 jx6Var2 = gx6Var4.O;
                                            try {
                                                if (gx6Var4.n.link != null) {
                                                    Context context = gx6Var4.getContext();
                                                    String str = gx6Var4.n.link;
                                                    jx6Var2.showDialog(new fx6(gx6Var4, context, str, str, jx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gx6 gx6Var5 = gx6Var;
                                            jx6 jx6Var3 = gx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gx6Var5.n;
                                            wi6 wi6Var = new wi6(1, jx6Var3.n);
                                            wi6Var.W = jx6Var3.w0;
                                            wi6Var.l0(tL_chatInviteExported2);
                                            jx6Var3.presentFragment(wi6Var);
                                            break;
                                        default:
                                            final gx6 gx6Var6 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = qo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(qo6.M0(2131745585, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gx6 gx6Var32 = gx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, qo6.M0(2131751200, null), new Runnable() { // from class: dx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b4) {
                                        case 0:
                                            final gx6 gx6Var2 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = qo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = qo6.M0(2131751456, null);
                                            alertDialog$Builder.j(qo6.M0(2131751521, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gx6 gx6Var32 = gx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            gx6 gx6Var3 = gx6Var;
                                            try {
                                                if (gx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gx6Var3.n.link));
                                                    x51.j(gx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gx6 gx6Var4 = gx6Var;
                                            jx6 jx6Var2 = gx6Var4.O;
                                            try {
                                                if (gx6Var4.n.link != null) {
                                                    Context context = gx6Var4.getContext();
                                                    String str = gx6Var4.n.link;
                                                    jx6Var2.showDialog(new fx6(gx6Var4, context, str, str, jx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gx6 gx6Var5 = gx6Var;
                                            jx6 jx6Var3 = gx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gx6Var5.n;
                                            wi6 wi6Var = new wi6(1, jx6Var3.n);
                                            wi6Var.W = jx6Var3.w0;
                                            wi6Var.l0(tL_chatInviteExported2);
                                            jx6Var3.presentFragment(wi6Var);
                                            break;
                                        default:
                                            final gx6 gx6Var6 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = qo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(qo6.M0(2131745585, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gx6 gx6Var32 = gx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, !gx6Var.n.permanent && jx6Var.t0);
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: dx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b6 = 1;
                                    switch (b3) {
                                        case 0:
                                            final gx6 gx6Var2 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gx6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gx6Var2.O.getParentActivity());
                                            alertDialog$Builder.a.V = qo6.M0(2131751457, null);
                                            alertDialog$Builder.a.X = qo6.M0(2131751456, null);
                                            alertDialog$Builder.j(qo6.M0(2131751521, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gx6 gx6Var32 = gx6Var2;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder, null);
                                            break;
                                        case 1:
                                            gx6 gx6Var3 = gx6Var;
                                            try {
                                                if (gx6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gx6Var3.n.link));
                                                    x51.j(gx6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gx6 gx6Var4 = gx6Var;
                                            jx6 jx6Var2 = gx6Var4.O;
                                            try {
                                                if (gx6Var4.n.link != null) {
                                                    Context context = gx6Var4.getContext();
                                                    String str = gx6Var4.n.link;
                                                    jx6Var2.showDialog(new fx6(gx6Var4, context, str, str, jx6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mk4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gx6 gx6Var5 = gx6Var;
                                            jx6 jx6Var3 = gx6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gx6Var5.n;
                                            wi6 wi6Var = new wi6(1, jx6Var3.n);
                                            wi6Var.W = jx6Var3.w0;
                                            wi6Var.l0(tL_chatInviteExported2);
                                            jx6Var3.presentFragment(wi6Var);
                                            break;
                                        default:
                                            final gx6 gx6Var6 = gx6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gx6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gx6Var6.O.getParentActivity());
                                            alertDialog$Builder2.a.X = qo6.M0(2131745587, null);
                                            alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                                            final byte b7 = 0;
                                            alertDialog$Builder2.j(qo6.M0(2131745585, null), new ve() { // from class: ex6
                                                @Override // ve
                                                public final void o(df dfVar, int i2) {
                                                    byte b72 = b7;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gx6 gx6Var32 = gx6Var6;
                                                    switch (b72) {
                                                        case 0:
                                                            gx6Var32.O.r0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gx6Var32.O.m0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            g19.z(null, 2131752532, alertDialog$Builder2, null);
                                            break;
                                    }
                                }
                            }, qo6.M0(2131745584, null), jx6Var.t0, true);
                        }
                        I.Z(jx6Var.b.c1(gx6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 2:
                ((s77) obj).dismiss();
                break;
            case 3:
                zi7 zi7Var = (zi7) obj;
                zi7.b(zi7Var.getContext(), zi7Var.a, zi7Var.n, false, zi7Var.y, new c57(zi7Var, (byte) 8), zi7Var.c);
                break;
            case 4:
                gk7 gk7Var = (gk7) obj;
                long j = gk7Var.b;
                if (!gk7Var.n.I4()) {
                    if (gk7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) gk7Var.getParentLayout().getFragmentStack().get(gk7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof rx1) && ((rx1) eVar).e.id == j) {
                            gk7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle j2 = qz6.j(j, "chat_id");
                    j2.putInt("message_id", gk7Var.c);
                    j2.putBoolean("need_remove_previous_same_chat_activity", false);
                    gk7Var.presentFragment(new rx1(j2));
                    break;
                }
                break;
            case 5:
                ((jk7) obj).dismiss();
                break;
            case 6:
                ((w18) obj).s0();
                break;
            case 7:
                ((lod) obj).setChecked(!r13.e.h);
                break;
            case 8:
                ((xa8) obj).onBackPressed();
                break;
            case 9:
                ((pf5) obj).run();
                break;
            case 10:
                Pattern pattern = dl.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = qo6.M0(2131750511, null);
                alertDialog$Builder.a.X = qo6.M0(2131750510, null);
                alertDialog$Builder.j(qo6.M0(2131751964, null), null);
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
                hf8 hf8Var = (hf8) obj;
                if (!hf8Var.a.getAnimatedDrawable().m0) {
                    hf8Var.a.getAnimatedDrawable().J(0, false, false);
                    hf8Var.a.d();
                    break;
                }
                break;
            case 13:
                ((PasskeysActivity) obj).m0(view);
                break;
            case 14:
                nh8 nh8Var = (nh8) obj;
                if (!nh8Var.N) {
                    int i2 = nh8Var.Q;
                    if ((i2 != 4 || nh8Var.P != 2) && i2 != 0) {
                        nh8Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + nh8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + nh8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + nh8Var.O);
                            nh8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dl.r0(nh8Var.U, null, qo6.M0(2131747768, null), null);
                            return;
                        }
                    }
                }
                break;
            case 15:
                ((ewb) obj).S();
                break;
            case 16:
                ((nn8) obj).dismiss();
                break;
            case 17:
                no8 no8Var = (no8) obj;
                rx1 rx1Var = no8Var.L;
                if (rx1Var != null && rx1Var.f8()) {
                    dl.J(no8Var.getParentActivity(), rx1Var.a(), new jo8(no8Var, b4));
                    break;
                } else {
                    no8Var.i0(no8Var.b, no8Var.c, true, 0);
                    no8Var.finishFragment();
                    break;
                }
            case 18:
                cp8 cp8Var = (cp8) obj;
                cp8Var.d = cp8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                cp8Var.b(true);
                cp8Var.c.onClick(cp8Var);
                break;
            case 19:
                cp8 cp8Var2 = (cp8) view;
                int intValue = ((Integer) cp8Var2.getTag()).intValue();
                sp8 sp8Var = (sp8) ((ma2) obj).e;
                if (intValue == sp8Var.H) {
                    sp8Var.R = cp8Var2.getCurrentColor();
                } else {
                    sp8Var.S = cp8Var2.getCurrentColor();
                }
                do4 do4Var = sp8Var.p0;
                if (do4Var != null) {
                    do4Var.b(false, false, false);
                }
                sp8Var.d();
                break;
            case 20:
                bq8 bq8Var = (bq8) obj;
                rx1 rx1Var2 = bq8Var.Y;
                if (rx1Var2 != null && rx1Var2.f8()) {
                    dl.J(bq8Var.getParentActivity(), rx1Var2.a(), new tp8(bq8Var, 1 == true ? 1 : 0));
                    break;
                } else {
                    bq8Var.r0(0, true);
                    break;
                }
                break;
            case 21:
                eq8 eq8Var = (eq8) obj;
                dq8 dq8Var = eq8Var.d;
                if (dq8Var != null) {
                    ((no8) ((ma2) ((ha8) dq8Var).b).e).h0(eq8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 22:
                nt8 nt8Var = (nt8) obj;
                if (nt8Var != null) {
                    nt8Var.z(0, an.M(64.0f), false);
                    break;
                }
                break;
            case 23:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((ma2) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                yt8 yt8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = yt8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.P2();
                        break;
                    }
                } else {
                    int D = yt8Var.D(indexOf, photoViewer.m0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((ju8) obj).a.H.url)));
                break;
            case 25:
                ((uu8) obj).s.getSwipeBack().b(true);
                break;
            case 26:
                ((bq1) obj).run();
                break;
            case 27:
                sy8 sy8Var = (sy8) obj;
                boolean[] zArr = sy8Var.x;
                CharSequence[] charSequenceArr = sy8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    vy8 vy8Var = (vy8) view.getParent();
                    pp9 J = sy8Var.c.J(vy8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i3 = b - sy8Var.r0;
                        if (sy8Var.M && i3 < sy8Var.y) {
                            int i4 = -sy8Var.S;
                            sy8Var.S = i4;
                            an.F3(i4, vy8Var, null);
                            oz0.H.a();
                            break;
                        } else {
                            sy8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = sy8Var.H - 1;
                            sy8Var.H = i6;
                            if (sy8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = sy8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                sy8Var.r = iArr;
                            }
                            if (sy8Var.H == charSequenceArr.length - 1) {
                                sy8Var.b.i((sy8Var.r0 + charSequenceArr.length) - 1);
                            }
                            pp9 N = sy8Var.c.N(b - 1);
                            EditTextBoldCursor textView = vy8Var.getTextView();
                            if (N != null) {
                                View view3 = N.a;
                                if (view3 instanceof vy8) {
                                    ((vy8) view3).getTextView().requestFocus();
                                    textView.clearFocus();
                                    sy8Var.s0();
                                    sy8Var.D0();
                                    czbVar = sy8Var.U;
                                    if (czbVar != null) {
                                        czbVar.f();
                                        sy8Var.U.setDelegate(null);
                                    }
                                    sy8Var.b.g(sy8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                an.x1(textView);
                                sy8Var.u0(true);
                            } else if (sy8Var.F0) {
                                sy8Var.u0(true);
                            }
                            textView.clearFocus();
                            sy8Var.s0();
                            sy8Var.D0();
                            czbVar = sy8Var.U;
                            if (czbVar != null) {
                            }
                            sy8Var.b.g(sy8Var.t0);
                        }
                    }
                }
                break;
            case 28:
                ((fz8) obj).b(true);
                break;
            default:
                ((fz8) ((wp0) obj).c).b(true);
                break;
        }
    }
}
