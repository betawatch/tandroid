// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongFunction;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class ij {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static hd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747018, null));
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        int i = etb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, etb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(ue6.M0(2131747014, null), new ne(activity, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        return hdVar;
    }

    public static hd B(Activity activity, boolean z, TLRPC.User user, oi7 oi7Var, atb atbVar) {
        int[] iArr = new int[1];
        String[] strArr = {ue6.M0(2131745332, null), ue6.M0(2131745331, null), ue6.M0(2131745330, null), ue6.M0(2131745329, null)};
        LinearLayout l = nf4.l(activity, 1);
        l.setPadding(0, 0, 0, gl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(ue6.M0(2131748587, null));
        } else if (user != null) {
            textView.setText(ue6.a0(null, null, 2131748584, rgc.k(user, true)));
        } else {
            textView.setText(ue6.M0(2131748585, null));
        }
        cub.X(textView, etb.j5, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ue6.a0 ? 5 : 3) | 48);
        l.addView(textView, vxe.t(-2, -2, (ue6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.d = (byte) 42;
            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            b79Var.setTag(Integer.valueOf(i));
            a(b79Var, etb.g7, etb.E5, atbVar);
            b79Var.b(strArr[i], iArr[0] == i);
            l.addView(b79Var);
            b79Var.setOnClickListener(new mf(iArr, l));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = ue6.M0(2131748586, null);
        } else {
            int i2 = etb.L5;
            int g = atbVar != null ? atbVar.g(i2) : etb.w0(null, i2, false);
            hdVar.c0 = new nja(activity, 0);
            hdVar.d0 = g;
            hdVar.e0 = -1;
            if (atbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131745174, null), new o(iArr, oi7Var, (byte) 7));
        alertDialog$Builder.h(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static yx0 C(final long j, final long j2, final atb atbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        yx0 i = zo8.i(eVar.getParentActivity(), false, 1, atbVar);
        i.O = ue6.M0(2131747638, null);
        i.P = true;
        CharSequence[] charSequenceArr = {ue6.a0("MuteFor", null, 2131748055, ue6.G(1, "Hours", new Object[0])), ue6.a0("MuteFor", null, 2131748055, ue6.G(8, "Hours", new Object[0])), ue6.a0("MuteFor", null, 2131748055, ue6.G(2, "Days", new Object[0])), ue6.M0(2131748056, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: sg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                pt7.n(dgc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (p31.a(eVar2)) {
                    p31.z(eVar2, i3, 0, atbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, atb atbVar, gj gjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = etb.j5;
        if (atbVar != null) {
            w0 = atbVar.g(i);
            w02 = atbVar.g(etb.h5);
            atbVar.g(etb.Aj);
            atbVar.g(etb.Ej);
            atbVar.g(etb.E8);
            atbVar.g(etb.G8);
            atbVar.g(etb.i6);
            w03 = atbVar.g(etb.Ji);
            w04 = atbVar.g(etb.Fi);
            w05 = atbVar.g(etb.Hi);
        } else {
            w0 = etb.w0(null, i, false);
            w02 = etb.w0(null, etb.h5, false);
            etb.w0(null, etb.Aj, false);
            etb.w0(null, etb.Ej, false);
            etb.w0(null, etb.E8, false);
            etb.w0(null, etb.G8, false);
            etb.w0(null, etb.i6, false);
            w03 = etb.w0(null, etb.Ji, false);
            w04 = etb.w0(null, etb.Fi, false);
            w05 = etb.w0(null, etb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        int[] iArr = {30, 60, or7.E1, or7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        vi viVar = new vi(context, atbVar, iArr);
        viVar.setMinValue(0);
        viVar.setMaxValue(20);
        viVar.setTextColor(w0);
        viVar.setValue(0);
        byte b = 1;
        viVar.setFormatter(new og(iArr, b));
        qi qiVar = new qi(context, viVar, b);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131748053, null));
        textView.setTextColor(w0);
        et2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        wb wbVar = new wb(context, (byte) 6);
        linearLayout.addView(viVar, vxe.l(1.0f, 0, or7.s4));
        viVar.setOnValueChangedListener(new ag((byte) 18));
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        wbVar.setBackgroundDrawable(etb.i0(M, M, M, M, i2, i3, i3));
        wbVar.setText(ue6.M0(2131753851, null));
        qiVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new bg((Object) iArr, (Object) viVar, (Object) gjVar, (Object) sedVar, (byte) 2));
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = qiVar;
        yx0Var.show();
        yx0Var.o0(w02);
        yx0Var.H(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = etb.L5;
        hashMap.put("info1", Integer.valueOf(etb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(etb.w0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, etb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        hdVar.X = true;
        alertDialog$Builder.j(ue6.M0(2131751998, null), null);
        hdVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hd F(Activity activity, long j, final long j2, int i, final Runnable runnable, atb atbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{ue6.M0(2131747594, null), ue6.M0(2131747596, null), ue6.M0(2131747595, null), ue6.M0(2131747597, null), ue6.M0(2131747593, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = ue6.M0(2131747596, null);
                charSequenceArr2[1] = ue6.M0(2131747595, null);
                charSequenceArr2[c] = ue6.M0(2131747597, null);
                charSequenceArr2[3] = ue6.M0(2131747593, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = ue6.M0(2131747596, null);
            charSequenceArr22[1] = ue6.M0(2131747595, null);
            charSequenceArr22[c] = ue6.M0(2131747597, null);
            charSequenceArr22[3] = ue6.M0(2131747593, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = nf4.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, atbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.setPadding(gl.M(4.0f), i7, gl.M(4.0f), i7);
            b79Var.setTag(Integer.valueOf(i8));
            a(b79Var, etb.g7, etb.E5, atbVar);
            b79Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            l.addView(b79Var);
            b79Var.setOnClickListener(new View.OnClickListener() { // from class: xf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i10 = iArr2[0];
                        if (i10 == 0) {
                            i9 = 3;
                        } else if (i10 == 1) {
                            i9 = 4;
                        } else if (i10 == 2) {
                            i9 = 5;
                        } else if (i10 != 3) {
                            i9 = 1;
                        }
                        edit.putInt("priority_" + j4, i9);
                        pt7.n(dgc.t0).f(j4, j2);
                    } else {
                        int i11 = iArr2[0];
                        int i12 = i11 == 0 ? 4 : i11 == 1 ? 5 : i11 == 2 ? 0 : 1;
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        pt7.n(dgc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = ue6.M0(2131747620, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static void G(int i, long j, d73 d73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            mg mgVar = new mg(i, j, d73Var, context, photo);
            yx0 yx0Var = new yx0(1, (atb) d73Var, context, true);
            yx0Var.G();
            yx0Var.O = ue6.M0(2131745926, null);
            yx0Var.P = true;
            CharSequence[] charSequenceArr = {ue6.M0(2131745935, null), ue6.M0(2131745941, null), ue6.M0(2131745934, null), ue6.M0(2131745943, null), ue6.M0(2131745940, null), ue6.M0(2131745938, null), ue6.M0(2131745937, null), ue6.M0(2131745939, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ng ngVar = new ng(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, d73Var, mgVar, (byte) 0);
            yx0Var.L = charSequenceArr;
            yx0Var.M = iArr;
            yx0Var.K = ngVar;
            yx0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v45, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [yc7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static sed H(final Context context, final long j, long j2, int i, boolean z, final gj gjVar, Runnable runnable, fj fjVar, atb atbVar) {
        ?? r22;
        zh zhVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        pu7 pu7Var;
        long j3;
        int i2;
        r7 r7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i3;
        int i4;
        zh zhVar2;
        String[] strArr2;
        int[] iArr2;
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        yx0 yx0Var;
        final r7 r7Var3;
        int i5;
        w69 w69Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = dgc.h(dgc.t0).e();
        final sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        pu7 pu7Var2 = new pu7(context, atbVar);
        int i6 = fjVar.a;
        int i7 = fjVar.c;
        int i8 = fjVar.b;
        pu7Var2.setTextColor(i6);
        pu7Var2.setTextOffset(gl.M(10.0f));
        pu7Var2.setItemCount(5);
        final ci ciVar = new ci(context, atbVar);
        ciVar.setWrapSelectorWheel(true);
        ciVar.setAllItemsCount(24);
        ciVar.setItemCount(5);
        ciVar.setTextColor(i6);
        ciVar.setTextOffset(-gl.M(10.0f));
        final di diVar = new di(context, atbVar);
        diVar.setWrapSelectorWheel(true);
        diVar.setAllItemsCount(60);
        diVar.setItemCount(5);
        diVar.setTextColor(i6);
        diVar.setTextOffset(-gl.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        zh zhVar3 = new zh(context, pu7Var2, ciVar, diVar, (byte) 1);
        zhVar3.setClipToPadding(false);
        zhVar3.setClipChildren(false);
        zhVar3.setOrientation(1);
        frameLayout2.addView(zhVar3, vxe.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        zhVar3.addView(frameLayout4, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView4.setText(ue6.M0(2131745229, null));
        } else {
            r22 = 0;
            textView4.setText(ue6.M0(2131745574, null));
        }
        textView4.setTextColor(i6);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(gl.o());
        frameLayout4.addView(textView4, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!bh3.D(j) || j == e || (X1 = fg7.s1(dgc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            zhVar = zhVar3;
            context2 = context;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            zArr = zArr4;
            pu7Var = pu7Var2;
            j3 = e;
            i2 = -1;
            r7Var = null;
        } else {
            String k = rgc.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout3;
            zArr = zArr4;
            zhVar = zhVar3;
            pu7Var = pu7Var2;
            j3 = e;
            i2 = -1;
            r7 r7Var4 = new r7(context, null, 0, fjVar.a, false, atbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(z2);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(R.drawable.ic_ab_other);
            r7Var4.setBackground(etb.f0(i7, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(r7Var4, vxe.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, ue6.a0(null, null, 2131745565, str));
            r7Var4.setContentDescription(ue6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        byte b = 13;
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, fjVar, b));
            zArr2 = zArr;
            r7Var.setDelegate(new he((Object) gjVar, (Object) zArr2, (Object) sedVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        w69 w69Var2 = new w69(context2);
        final t69 t69Var = new t69(R.raw.notify_toggle, gl.M(24.0f), gl.M(24.0f), true, null);
        t69Var.E(true);
        t69Var.h = true;
        t69Var.start();
        t69Var.H(40);
        t69Var.K(40);
        w69Var2.setScaleType(ImageView.ScaleType.CENTER);
        w69Var2.setAnimation(t69Var);
        w69Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        w69Var2.setBackground(etb.f0(i7, 1, i2));
        viewGroup.addView(w69Var2, vxe.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zh zhVar4 = zhVar;
        zhVar4.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final wb wbVar = new wb(context2, (byte) 1);
        linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(365);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new e((byte) 18));
        final pu7 pu7Var3 = pu7Var;
        final long j4 = j3;
        nu7 nu7Var = new nu7() { // from class: we
            @Override // nu7
            public final void e(pu7 pu7Var4, int i9) {
                ij.g(wb.this, null, 0L, 0L, j4 == j ? 1 : 0, pu7Var3, ciVar, diVar);
            }
        };
        pu7Var3.setOnValueChangedListener(nu7Var);
        ciVar.setMinValue(0);
        ciVar.setMaxValue(23);
        linearLayout.addView(ciVar, vxe.l(0.2f, 0, or7.s4));
        ciVar.setFormatter(new e((byte) 20));
        ciVar.setOnValueChangedListener(nu7Var);
        diVar.setMinValue(0);
        diVar.setMaxValue(59);
        diVar.setValue(0);
        diVar.setFormatter(new e((byte) 21));
        linearLayout.addView(diVar, vxe.l(0.3f, 0, or7.s4));
        diVar.setOnValueChangedListener(nu7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                diVar.setValue(calendar2.get(12));
                ciVar.setValue(calendar2.get(11));
                pu7Var3 = pu7Var3;
                pu7Var3.setValue(timeInMillis);
            } else {
                pu7Var3 = pu7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(wbVar, null, 0L, 0L, j4 == j ? 1 : 0, pu7Var3, ciVar, diVar);
        if (ConnectionsManager.getInstance(dgc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, or7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{ue6.M0(2131748243, null), "Every minute", "Every 5 minutes", ue6.M0(2131748245, null), ue6.M0(2131748242, null), ue6.M0(2131748246, null), ue6.M0(2131748244, null), ue6.M0(2131748248, null), ue6.M0(2131748247, null), ue6.M0(2131748241, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{ue6.M0(2131748243, null), ue6.M0(2131748245, null), ue6.M0(2131748242, null), ue6.M0(2131748246, null), ue6.M0(2131748244, null), ue6.M0(2131748248, null), ue6.M0(2131748247, null), ue6.M0(2131748241, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i3 = i8;
            i4 = 0;
            zhVar2 = zhVar4;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int v = etb.v(i8, etb.p1(0.075f, i6));
            String[] strArr3 = strArr;
            int p1 = etb.p1(0.1f, i6);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i6);
            i4 = 0;
            textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            int M = gl.M(14.0f);
            int v2 = etb.v(v, p1);
            textView3.setBackground(etb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i3 = i8;
            strArr2 = strArr3;
            yc7 yc7Var = new yc7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            yc7Var.run();
            frameLayout5.addView(textView3, vxe.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = zhVar4;
            r2.addView(frameLayout5, vxe.o(-1, -2));
            r7Var2 = r7Var;
            r8 = yc7Var;
            textView2 = frameLayout5;
            zhVar2 = r2;
        }
        wbVar.setPadding(gl.M(34.0f), i4, gl.M(34.0f), i4);
        wbVar.setGravity(17);
        wbVar.setTextColor(fjVar.g);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int i9 = fjVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        wbVar.setBackground(wsb.e(i9, fArr));
        zhVar2.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        wbVar.setOnClickListener(new View.OnClickListener() { // from class: sf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j4 == j ? 1 : 0;
                pu7 pu7Var4 = pu7Var3;
                ci ciVar2 = ciVar;
                di diVar2 = diVar;
                boolean g = ij.g(null, null, 0L, 0L, i11, pu7Var4, ciVar2, diVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, pu7Var4.getValue());
                calendar4.set(11, ciVar2.getValue());
                calendar4.set(12, diVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                gjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((yx0) sedVar.a).w0.run();
            }
        });
        yx0 yx0Var2 = (yx0) sedVar.a;
        yx0Var2.N = frameLayout2;
        yx0Var2.show();
        yx0Var2.setOnDismissListener(new vf(runnable, zArr5));
        yx0Var2.o0(i10);
        yx0Var2.H(i10);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i5 = 1;
            w69Var = w69Var2;
            yx0Var = yx0Var2;
            textView3.setOnClickListener(new xg(frameLayout, atbVar, yx0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (yc7) r8));
        } else {
            yx0Var = yx0Var2;
            r7Var3 = r7Var2;
            i5 = 1;
            w69Var = w69Var2;
        }
        final kj5[] kj5VarArr = new kj5[i5];
        final yx0 yx0Var3 = yx0Var;
        final boolean[] zArr7 = zArr3;
        w69Var.setOnClickListener(new View.OnClickListener() { // from class: vd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b2 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                t69 t69Var2 = t69Var;
                int i11 = t69Var2.b0;
                if (z3) {
                    if (i11 < 40) {
                        t69Var2.H(40);
                    }
                    t69Var2.K(80);
                    t69Var2.start();
                } else {
                    if (i11 >= 40) {
                        t69Var2.H(0);
                    }
                    t69Var2.K(40);
                    t69Var2.start();
                }
                kj5[] kj5VarArr2 = kj5VarArr;
                kj5 kj5Var = kj5VarArr2[0];
                if (kj5Var != null) {
                    kj5Var.f(true);
                    kj5VarArr2[0] = null;
                }
                fg7 s1 = fg7.s1(dgc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = fg7.s1(dgc.t0).M0(Long.valueOf(-j6));
                kj5 kj5Var2 = new kj5(context, 3);
                kj5VarArr2[0] = kj5Var2;
                kj5Var2.s();
                kj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                kj5Var2.r(20.0f);
                kj5Var2.t(gl.M(12.0f), gl.M(4.0f), etb.p1(0.25f, -16777216));
                if (ae2.V(M02)) {
                    M0 = ue6.M0(zArr8[0] ? 2131745569 : 2131745573, null);
                } else if (M02 != null || X12 == null) {
                    M0 = ue6.M0(zArr8[0] ? 2131745567 : 2131745571, null);
                } else if (j6 == j4) {
                    M0 = ue6.M0(zArr8[0] ? 2131745566 : 2131745570, null);
                } else {
                    M0 = ue6.a0(null, null, zArr8[0] ? 2131745568 : 2131745572, rgc.l(X12));
                }
                kj5Var2.u(M0);
                kj5Var2.d = 5000L;
                kj5Var2.o(1.0f, -((r7Var3 != null ? 42 : -8) + 20));
                kj5Var2.r0 = new tg(kj5Var2, b2);
                yx0 yx0Var4 = yx0Var3;
                yx0Var4.b.setClipToPadding(false);
                yx0Var4.b.setClipChildren(false);
                yx0Var4.b.addView(kj5Var2, vxe.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                kj5Var2.w();
            }
        });
        return sedVar;
    }

    public static sed I(Context context, long j, gj gjVar, atb atbVar) {
        return H(context, j, -1L, 0, false, gjVar, null, new fj(atbVar), atbVar);
    }

    public static void J(Context context, long j, gj gjVar) {
        H(context, j, -1L, 0, false, gjVar, null, new fj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, atb atbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        if (str == null) {
            str = ue6.M0(R.string.AppName, null);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(ue6.M0(2131747545, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new sd(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static hd M(Context context, atb atbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = charSequence;
        alertDialog$Builder.j(str2, new sd(runnable, (byte) 4));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static m8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        m8Var.e = true;
        m8Var.c = (short) 220;
        m8Var.setOutsideTouchable(true);
        m8Var.setClippingEnabled(true);
        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
        m8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
        m8Var.setInputMethodMode(2);
        m8Var.getContentView().setFocusableInTouchMode(true);
        float f3 = 0.0f;
        View view2 = view;
        float f4 = 0.0f;
        while (view2 != view.getRootView()) {
            f3 += view2.getX();
            f4 += view2.getY();
            view2 = (View) view2.getParent();
            if (view2 == null) {
                break;
            }
        }
        m8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        m8Var.b();
        return m8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, atb atbVar, ti7 ti7Var) {
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        hj hjVar = new hj(context);
        hjVar.setTextSize(1, 16.0f);
        int i2 = etb.j5;
        cub.X(hjVar, i2, atbVar);
        cub.D(hjVar, etb.Oi, atbVar);
        hjVar.setHint(str3);
        hjVar.setFocusable(true);
        hjVar.setInputType(147457);
        hjVar.setImeOptions(6);
        hjVar.setMaxLines(10);
        hjVar.setPadding(gl.M(16.0f), gl.M(11.0f), gl.M(16.0f), gl.M(11.0f));
        hjVar.setCursorWidth(1.5f);
        hjVar.A(etb.q6, atbVar);
        if (str4 != null) {
            hjVar.setText(str4);
        }
        hjVar.setOnEditorActionListener(new ze(hjVar, i, ti7Var, hdVarArr, currentFocus, (byte) 0));
        hjVar.addTextChangedListener(new fi(i, hjVar));
        ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i2, atbVar)));
        ytb K = cub.K(0.06f, i2);
        hjVar.setBackground(b0);
        cub.j(hjVar, b0, K, null, atbVar);
        LinearLayout i3 = nm9.i(context, 1);
        i3.addView(hjVar, vxe.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new af(hjVar, i, ti7Var, b));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new e((byte) 19));
        hdVarArr[0] = hdVar;
        if (eVar != null) {
            gl.V2(X, eVar.getClassGuid());
        }
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.setOnDismissListener(new bf(hjVar, eVar, X, b));
        hdVarArr[0].setOnShowListener(new cf(hjVar, b));
        hdVarArr[0].show();
        hjVar.setSelection(hjVar.getText().length());
    }

    public static void P(Context context, e eVar, atb atbVar, ti7 ti7Var) {
        O(context, eVar, ue6.M0(2131744443, null), ue6.M0(2131744450, null), ue6.M0(2131744424, null), null, 12, ue6.M0(2131751710, null), atbVar, ti7Var);
    }

    public static sed Q(Context context, long j, final gj gjVar, atb atbVar, int i) {
        int i2;
        int i3;
        int w0 = etb.w0(null, etb.j5, false);
        int w02 = etb.w0(null, etb.h5, false);
        etb.w0(null, etb.Aj, false);
        etb.w0(null, etb.Ej, false);
        etb.w0(null, etb.E8, false);
        etb.w0(null, etb.G8, false);
        int i4 = etb.i6;
        etb.w0(null, i4, false);
        int w03 = etb.w0(null, etb.Ji, false);
        int w04 = etb.w0(null, etb.Fi, false);
        etb.w0(null, etb.Hi, false);
        if (context == null) {
            return null;
        }
        final sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        final pu7 pu7Var = new pu7(context, atbVar);
        pu7Var.setTextColor(w0);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        final aj ajVar = new aj(context, atbVar);
        ajVar.setWrapSelectorWheel(true);
        ajVar.setAllItemsCount(24);
        ajVar.setItemCount(5);
        ajVar.setTextColor(w0);
        ajVar.setTextOffset(-gl.M(10.0f));
        final bj bjVar = new bj(context, atbVar);
        bjVar.setWrapSelectorWheel(true);
        bjVar.setAllItemsCount(60);
        bjVar.setItemCount(5);
        bjVar.setTextColor(w0);
        bjVar.setTextOffset(-gl.M(34.0f));
        zh zhVar = new zh(context, pu7Var, ajVar, bjVar, (byte) 7);
        zhVar.setOrientation(1);
        LinearLayout i5 = nm9.i(context, 1);
        zhVar.addView(i5, vxe.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(i == 1 ? 2131744014 : 2131746809, null));
        textView.setTextColor(w0);
        et2.s(textView, 1, 20.0f);
        i5.addView(textView, vxe.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        cub.X(textView2, etb.z6, atbVar);
        et2.q(14.0f, 1, 2131746808, textView2, null);
        i5.addView(textView2, vxe.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(1);
        rt2 rt2Var = fg7.s1(dgc.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = rt2Var.g(timeUnit) << 1;
        final long g2 = fg7.s1(dgc.t0).l4.j.g(timeUnit) - 86400;
        final wb wbVar = new wb(context, (byte) 8);
        linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(365);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new xd(i6, (byte) 1));
        final int i7 = i == 1 ? 5 : 3;
        nu7 nu7Var = new nu7() { // from class: tf
            @Override // nu7
            public final void e(pu7 pu7Var2, int i8) {
                ij.g(wb.this, null, g, g2, i7, pu7Var, ajVar, bjVar);
            }
        };
        pu7Var.setOnValueChangedListener(nu7Var);
        ajVar.setMinValue(0);
        ajVar.setMaxValue(23);
        linearLayout.addView(ajVar, vxe.l(0.2f, 0, or7.s4));
        ajVar.setFormatter(new e((byte) 23));
        ajVar.setOnValueChangedListener(nu7Var);
        bjVar.setMinValue(0);
        bjVar.setMaxValue(59);
        bjVar.setValue(0);
        bjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(bjVar, vxe.l(0.3f, 0, or7.s4));
        bjVar.setOnValueChangedListener(nu7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = w02;
            i3 = i4;
        } else {
            long j2 = 1000 * j;
            i2 = w02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                bjVar.setValue(calendar.get(12));
                ajVar.setValue(calendar.get(11));
                pu7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(wbVar, null, g, g2, i7, pu7Var, ajVar, bjVar);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        wbVar.setBackground(wsb.e(w04, 8.0f));
        zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 4));
        final int i8 = i7;
        wbVar.setOnClickListener(new View.OnClickListener() { // from class: uf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i8;
                pu7 pu7Var2 = pu7Var;
                aj ajVar2 = ajVar;
                bj bjVar2 = bjVar;
                boolean g3 = ij.g(null, null, j3, j4, b, pu7Var2, ajVar2, bjVar2);
                long epochMilli = LocalDate.now().plusDays(pu7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ajVar2.getValue());
                calendar2.set(12, bjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                gjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((yx0) sedVar.a).w0.run();
            }
        });
        g4f.b(wbVar, 0.02f, 1.2f);
        wb wbVar2 = new wb(context, (byte) 9);
        wbVar2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar2.setGravity(17);
        wbVar2.setText(ue6.M0(i == 1 ? 2131748214 : 2131746806, null));
        wbVar2.setTextColor(w04);
        wbVar2.setTextSize(1, 14.0f);
        int M = gl.M(8.0f);
        int i9 = etb.d6;
        int w05 = etb.w0(null, i9, false);
        int w06 = etb.w0(null, i3, false);
        rf0 i0 = etb.i0(M, M, M, M, w05, w06, w06);
        ytb M2 = cub.M(i9);
        ytb M3 = cub.M(i3);
        wbVar2.setBackground(i0);
        cub.j(wbVar2, i0, M2, M3, null);
        zhVar.addView(wbVar2, vxe.t(-1, 48, 83, 16, 0, 16, 16));
        wbVar2.setOnClickListener(new c0(zArr, gjVar, sedVar, (byte) 3));
        g4f.b(wbVar2, 0.02f, 1.2f);
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = zhVar;
        yx0Var.show();
        yx0Var.setOnDismissListener(new h5(zArr));
        yx0Var.o0(i2);
        yx0Var.H(i2);
        return sedVar;
    }

    public static hd R(e eVar, atb atbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        t96 t96Var = new t96(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(ue6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ui(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        t96Var.setText(spannableString);
        t96Var.setTextSize(1, 16.0f);
        cub.G(t96Var, etb.k5, atbVar);
        cub.C(t96Var, etb.l5, atbVar);
        t96Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
        t96Var.setMovementMethod(new cl(b));
        cub.X(t96Var, etb.j5, atbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, eVar.getParentActivity());
        alertDialog$Builder.n(t96Var);
        String M0 = ue6.M0(2131753971, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, atb atbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        alertDialog$Builder.a.S = ue6.M0(2131748330, null);
        pu7 pu7Var = new pu7(context, null);
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            pu7Var.setValue(i);
        } else if (i == 30) {
            pu7Var.setValue(16);
        } else if (i == 60) {
            pu7Var.setValue(17);
        } else if (i == 3600) {
            pu7Var.setValue(18);
        } else if (i == 86400) {
            pu7Var.setValue(19);
        } else if (i == 604800) {
            pu7Var.setValue(20);
        } else if (i == 0) {
            pu7Var.setValue(0);
        }
        pu7Var.setFormatter(new ag((byte) 8));
        alertDialog$Builder.n(pu7Var);
        alertDialog$Builder.g(ue6.M0(2131751311, null), new o(encryptedChat, pu7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, dtb dtbVar, ctb ctbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        hj hjVar = new hj(parentActivity);
        String str2 = null;
        hjVar.setBackground(null);
        cub.F(hjVar, etb.u5, etb.v5, etb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = ue6.M0(2131748001, null);
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131751710, null), new ew9((byte) 27));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(gl.T2(ue6.M0(2131751071, null)));
        } else {
            textView.setText(ue6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
        int i3 = etb.j5;
        cub.X(textView, i3, null);
        linearLayout.addView(textView, vxe.o(-1, -2));
        hjVar.setTextSize(1, 16.0f);
        cub.X(hjVar, i3, null);
        hjVar.setMaxLines(1);
        hjVar.setLines(1);
        hjVar.setInputType(16385);
        hjVar.setGravity(51);
        hjVar.setSingleLine(true);
        hjVar.setImeOptions(6);
        hjVar.A(etb.G6, null);
        hjVar.setCursorSize(gl.M(20.0f));
        hjVar.setCursorWidth(1.5f);
        hjVar.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView(hjVar, vxe.t(-1, 36, 51, 24, 6, 24, 0));
        hjVar.setOnEditorActionListener(new lh((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        m00.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        m00.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        m00.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        m00.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        m00.r(16711680, hashMap, "Red", 16711807, "Rose");
        m00.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        m00.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        m00.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        m00.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        m00.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        m00.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        m00.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        m00.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        m00.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        m00.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        m00.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        m00.r(65280, hashMap, "Green", 43115, "Jade");
        m00.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        m00.r(776785, hashMap, "Malachite", 10026904, "Mint");
        m00.r(11394989, hashMap, "Moss", 3234721, "Azure");
        m00.r(or7.d4, hashMap, "Blue", 18347, "Cobalt");
        m00.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        m00.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        m00.r(128, hashMap, "Navy", 3101086, "Sapphire");
        m00.r(7788522, hashMap, "Sky", 32896, "Teal");
        m00.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        m00.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        m00.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        m00.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        m00.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        m00.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        m00.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        m00.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        m00.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        m00.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        m00.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        m00.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        m00.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        m00.r(15653316, hashMap, "Almond", 16776656, "Cream");
        m00.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        m00.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        m00.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        m00.r(16777215, hashMap, "White", 8421504, "Gray");
        m00.r(0, hashMap, "Black", 15266260, "Chrome");
        m00.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        m00.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        m00.r(2499381, hashMap, "Steel", 5220413, "Apple");
        m00.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        m00.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        ctb i4 = ctbVar == null ? etb.B0().i(false) : ctbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = gl.q(etb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Iterator it = hashMap.entrySet().iterator();
        int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i6 = (red + red2) / 2;
            int i7 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = rw6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        hjVar.setText(str);
        hjVar.setSelection(hjVar.length());
        cf cfVar = new cf(hjVar, b);
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(cfVar);
        eVar.showDialog(hdVar);
        hjVar.requestFocus();
        hdVar.c(-1).setOnClickListener(new mh(eVar, hjVar, ctbVar, dtbVar, hdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, vhc vhcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int w0 = etb.w0(null, etb.j5, false);
        int w02 = etb.w0(null, etb.h5, false);
        etb.w0(null, etb.Aj, false);
        etb.w0(null, etb.Ej, false);
        etb.w0(null, etb.E8, false);
        etb.w0(null, etb.G8, false);
        etb.w0(null, etb.i6, false);
        etb.w0(null, etb.Ji, false);
        etb.w0(null, etb.Fi, false);
        etb.w0(null, etb.Hi, false);
        final byte b2 = 1;
        yx0 i4 = zo8.i(activity, false, 1, null);
        i4.u0 = false;
        yh yhVar = new yh(activity, null);
        zh zhVar = new zh(activity, yhVar);
        zhVar.setOrientation(0);
        zhVar.setWeightSum(1.0f);
        yhVar.setAllItemsCount(24);
        yhVar.setItemCount(5);
        yhVar.setTextColor(w0);
        yhVar.setGravity(5);
        yhVar.setTextOffset(-gl.M(12.0f));
        ai aiVar = new ai(activity, null);
        aiVar.setWrapSelectorWheel(true);
        aiVar.setAllItemsCount(60);
        aiVar.setItemCount(5);
        aiVar.setTextColor(w0);
        aiVar.setGravity(3);
        aiVar.setTextOffset(gl.M(12.0f));
        final ig igVar = new ig(i2, i3, yhVar, aiVar, i, zhVar);
        zhVar.addView(yhVar, vxe.l(0.5f, 0, or7.s4));
        yhVar.setFormatter(new ag((byte) 9));
        yhVar.setOnValueChangedListener(new nu7() { // from class: jg
            @Override // nu7
            public final void e(pu7 pu7Var, int i5) {
                byte b3 = b;
                ig igVar2 = igVar;
                switch (b3) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        break;
                    default:
                        igVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        zhVar.addView(aiVar, vxe.l(0.5f, 0, or7.s4));
        aiVar.setFormatter(new ag((byte) 10));
        aiVar.setOnValueChangedListener(new nu7() { // from class: jg
            @Override // nu7
            public final void e(pu7 pu7Var, int i5) {
                byte b3 = b2;
                ig igVar2 = igVar;
                switch (b3) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        break;
                    default:
                        igVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        igVar.a(Boolean.FALSE);
        bi biVar = new bi(activity, yhVar, aiVar);
        biVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        biVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        biVar.addView(zhVar, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o51 o51Var = new o51(null, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ue6.M0(2131745387, null), false, true);
        o51Var.setOnClickListener(new g5(r1, b2));
        biVar.addView(o51Var, vxe.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = biVar;
        i4.show();
        i4.setOnDismissListener(new bf(vhcVar, yhVar, aiVar, b2));
        i4.o0(w02);
        i4.H(w02);
        yx0[] yx0VarArr = {i4};
    }

    public static hd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, atb atbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
        boolean z = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{ue6.M0(2131743255, null), ue6.M0(2131745081, null), ue6.M0(2131748466, null), ue6.M0(2131743254, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{ue6.M0(2131743254, null), ue6.M0(2131743255, null), ue6.M0(2131745081, null), ue6.M0(2131748466, null), ue6.M0(2131747535, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = nf4.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            b79Var.setTag(Integer.valueOf(i3));
            a(b79Var, etb.g7, etb.E5, atbVar);
            b79Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            l.addView(b79Var);
            b79Var.setOnClickListener(new View.OnClickListener() { // from class: of
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                    long j3 = j;
                    String str3 = str2;
                    if (j3 != 0) {
                        int i4 = iArr2[0];
                        if (i4 == 0) {
                            edit.putInt(str3, 0);
                        } else if (i4 == 1) {
                            edit.putInt(str3, 1);
                        } else if (i4 == 2) {
                            edit.putInt(str3, 3);
                        } else if (i4 == 3) {
                            edit.putInt(str3, 2);
                        }
                        pt7.n(dgc.t0).f(j3, j2);
                    } else {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str3, 2);
                        } else if (i5 == 1) {
                            edit.putInt(str3, 0);
                        } else if (i5 == 2) {
                            edit.putInt(str3, 1);
                        } else if (i5 == 3) {
                            edit.putInt(str3, 3);
                        } else if (i5 == 4) {
                            edit.putInt(str3, 4);
                        }
                        if (str3.equals("vibrate_channel")) {
                            pt7.n(dgc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            pt7.n(dgc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = dgc.t0;
                            if (equals) {
                                pt7.n(i6).g(4);
                            } else {
                                pt7.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = ue6.M0(2131743256, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static hd W(Context context, atb atbVar, String[] strArr, int i, String str, String str2, su2 su2Var) {
        atb atbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    atbVar2 = atbVar;
                    z = true;
                    break;
                }
            }
        }
        atbVar2 = atbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, context);
        int i2 = etb.L5;
        alertDialog$Builder.l(i, 72, etb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = gl.T2(str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        alertDialog$Builder.j(ue6.M0(z ? 2131747014 : 2131752882, null), new zf(z, (Object) context, (Object) atomicBoolean, (Object) su2Var, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131752877, null), new o(atomicBoolean, su2Var, (byte) 6));
        hdVar.setOnDismissListener(new ff(atomicBoolean, su2Var, b));
        return hdVar;
    }

    public static void X(int i, long j, int i2, vhc vhcVar) {
        Y(i, j, i2, vhcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, vhc vhcVar, long j2) {
        atb d73Var;
        atb atbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = fg7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = bh3.j(fg7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        j2b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            vhcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final be beVar = new be(i, j3, j, vhcVar, j4, (byte) 1);
        if (j4 <= fg7.s1(i).Y3.getLong(zo8.n(j, "ask_paid_message_", "_price"), 0L)) {
            beVar.run();
            return true;
        }
        Activity v0 = gl.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                atbVar = null;
                String r = bh3.r(i, j);
                if (ae2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, ue6.M0(2131748297, null), spannableStringBuilder, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new vhc() { // from class: le
                    @Override // vhc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = fg7.s1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(zo8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            j2b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        gl.d3(beVar);
                    }
                }, atbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                d73Var = S.getResourceProvider();
                atbVar = d73Var;
                String r2 = bh3.r(i, j);
                if (ae2.o0(i, j)) {
                    r2 = qq4.i(i, j);
                } else if (S instanceof ov1) {
                    ov1 ov1Var = (ov1) S;
                    if (ov1Var.v4 && ov1Var.a() == j && (chat = ov1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = bh3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, ue6.M0(2131748297, null), spannableStringBuilder2, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new vhc() { // from class: le
                            @Override // vhc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = fg7.s1(i4).Y3.edit();
                                    long j5 = j;
                                    edit.putLong(zo8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    j2b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                gl.d3(beVar);
                            }
                        }, atbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, ue6.M0(2131748297, null), spannableStringBuilder22, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new vhc() { // from class: le
                    @Override // vhc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = fg7.s1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(zo8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            j2b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        gl.d3(beVar);
                    }
                }, atbVar, true);
                return true;
            }
        }
        d73Var = new d73();
        atbVar = d73Var;
        String r22 = bh3.r(i, j);
        if (ae2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, ue6.M0(2131748297, null), spannableStringBuilder222, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new vhc() { // from class: le
            @Override // vhc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = fg7.s1(i4).Y3.edit();
                    long j5 = j;
                    edit.putLong(zo8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    j2b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                gl.d3(beVar);
            }
        }, atbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, vhc vhcVar) {
        atb d73Var;
        atb atbVar;
        if (arrayList.isEmpty()) {
            vhcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = fg7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = bh3.j(fg7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            j2b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && fg7.s1(i).Y3.getLong(zo8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            vhcVar.a(hashMap);
            return false;
        }
        Activity v0 = gl.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                atbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ue6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, ue6.M0(2131748297, null), spannableStringBuilder, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, atbVar, vhcVar, v0, arrayList, hashMap), atbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                d73Var = S.getResourceProvider();
                atbVar = d73Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ue6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, ue6.M0(2131748297, null), spannableStringBuilder2, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, atbVar, vhcVar, v0, arrayList, hashMap), atbVar, true);
                return true;
            }
        }
        d73Var = new d73();
        atbVar = d73Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ue6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, ue6.M0(2131748297, null), spannableStringBuilder22, ue6.M0(2131748310, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, atbVar, vhcVar, v0, arrayList, hashMap), atbVar, true);
        return true;
    }

    public static void a(b79 b79Var, int i, int i2, atb atbVar) {
        for (int i3 = 0; i3 < b79Var.getChildCount(); i3++) {
            View childAt = b79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                cub.O((RadioButton) childAt, i, i2, atbVar);
                return;
            }
        }
        b79Var.a(etb.v0(i, atbVar), etb.v0(i2, atbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = fg7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = bh3.j(fg7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > fg7.s1(i).Y3.getLong(zo8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        pu7Var3.setMaxValue(i5);
        pu7Var3.setMinValue(i2);
        int value = pu7Var3.getValue();
        pu7Var2.setMaxValue(value == i5 ? i6 : 11);
        pu7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = pu7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        pu7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        pu7Var.setMinValue(i);
    }

    public static void b0(hj hjVar, hd hdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            gl.u1(hjVar);
            String obj = hjVar.getText().toString();
            int i = etb.a;
            dtb dtbVar = new dtb();
            dtbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            dtbVar.a = obj;
            etb.g0 = etb.Z0(etb.I.j0);
            dtbVar.F = dgc.t0;
            etb.v1(dtbVar, true, true, false);
            or7.e().k(or7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), dtbVar);
            hdVar.dismiss();
            SharedPreferences e1 = fg7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), ue6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public static long c(o51 o51Var, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, pu7 pu7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((pu7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (pu7Var2.getValue() - 120) % 12);
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = pu7Var.getValue();
        int value3 = pu7Var3.getValue();
        int value4 = pu7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (o51Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            o51Var.setText(ue6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hd c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = j2b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = bh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = bh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = bh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = bh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = bh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        j2b.v(i, false).n(new Runnable() { // from class: rg
                            @Override // java.lang.Runnable
                            public final void run() {
                                atb d73Var;
                                Activity v0 = gl.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        d73Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        d73Var = S.getResourceProvider();
                                    }
                                    atb atbVar = d73Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new c4b(v0, atbVar, l, 13, bh3.r(i2, j2), new jc((byte) 10), j2).show();
                                }
                                d73Var = new d73();
                                atb atbVar2 = d73Var;
                                int i22 = i;
                                long j22 = j;
                                new c4b(v0, atbVar2, l, 13, bh3.r(i22, j22), new jc((byte) 10), j22).show();
                            }
                        }, true, true);
                        return null;
                    }
                }
                j = m;
                if (l > 0) {
                }
            } else {
                if (tL_error.text.equals("JOIN_GUARD_TIMEOUT")) {
                    r0(eVar, ue6.M0(2131749112, null), ue6.M0(2131749113, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = bh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = rgc.k(fg7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, ue6.M0(2131748282, null), ue6.a0(null, null, 2131748283, str2), null);
                    fg7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131748998, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131748990, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, ue6.M0(2131748999, null), ue6.M0(2131749004, null), null);
                            return null;
                        }
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131749005, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131749001, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131749003, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131749000, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131749002, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, ue6.M0(2131748999, null), ue6.M0(2131748997, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, ue6.M0(2131748999, null), ue6.M0(2131751062, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, ue6.M0(2131748925, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, ue6.M0(2131750639, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), ue6.M0(2131743462, null), true);
                            return null;
                        }
                        r0(Q2, null, ue6.M0(2131751062, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = or7.M0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new o76(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new h2c(0));
                                return null;
                            }
                            eVar.presentFragment(new h2c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            or7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new o76(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new h2c(2));
                                return null;
                            }
                            e eVar2 = Q3;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar2);
                                return null;
                            }
                            e0(tL_error, eVar2, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                            e Q4 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q4.getParentActivity() != null) {
                                    Q4.showDialog(new o76(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new h2c(2));
                                return null;
                            }
                            e eVar3 = Q4;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar3);
                                return null;
                            }
                            e0(tL_error, eVar3, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_messages_editMessage) {
                            if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                if (eVar != null) {
                                    r0(eVar, null, ue6.M0(2131751228, null), null);
                                    return null;
                                }
                                t0(ue6.M0(2131751228, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? bh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? bh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? bh3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? bh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? bh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? bh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? bh3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            or7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            or7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(ue6.M0(2131748272, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? fg7.s1(i).M0(Long.valueOf(-m3)) : null;
                                String str7 = tL_error.text;
                                str7.getClass();
                                switch (str7.hashCode()) {
                                    case -1813346101:
                                        if (str7.equals("CHAT_SEND_VOICES_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -1755013292:
                                        if (str7.equals("CHAT_SEND_PLAIN_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -1463451737:
                                        if (str7.equals("CHAT_SEND_AUDIOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -446466679:
                                        if (str7.equals("CHAT_SEND_POLL_FORBIDDEN")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 469767429:
                                        if (str7.equals("CHAT_SEND_DOCS_FORBIDDEN")) {
                                            c = 4;
                                            break;
                                        }
                                        break;
                                    case 788688112:
                                        if (str7.equals("CHAT_SEND_ROUNDVIDEOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case 963091938:
                                        if (str7.equals("CHAT_SEND_VIDEOS_FORBIDDEN")) {
                                            c = 6;
                                            break;
                                        }
                                        break;
                                    case 1100757753:
                                        if (str7.equals("CHAT_SEND_GIFS_FORBIDDEN")) {
                                            c = 7;
                                            break;
                                        }
                                        break;
                                    case 1146489803:
                                        if (str7.equals("CHAT_SEND_PHOTOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case 1701620704:
                                        if (str7.equals("CHAT_SEND_STICKERS_FORBIDDEN")) {
                                            c = '\t';
                                            break;
                                        }
                                        break;
                                }
                                /*  JADX ERROR: Method code generation error
                                    java.lang.NullPointerException: Switch insn not found in header
                                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                                    */
                                /*
                                    Method dump skipped, instructions count: 2628
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: ij.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):hd");
                            }

                            public static void d(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                pu7Var3.setMinValue(i2);
                                int value = pu7Var3.getValue();
                                pu7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = pu7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                pu7Var.setMinValue(i);
                            }

                            public static void d0(Context context, atb atbVar, String str, TLRPC.WebPage webPage, final vhc vhcVar, f72 f72Var) {
                                Activity X = gl.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final hd[] hdVarArr = new hd[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                                String M0 = ue6.M0(2131746867, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131746868, null);
                                final mi miVar = new mi(context);
                                miVar.setTextSize(1, 16.0f);
                                int i = etb.j5;
                                cub.X(miVar, i, atbVar);
                                cub.D(miVar, etb.Oi, atbVar);
                                miVar.setHint(ue6.M0(2131746866, null));
                                miVar.setInputType(17);
                                miVar.setImeOptions(6);
                                miVar.setMaxLines(10);
                                miVar.setSingleLine(false);
                                miVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(13.0f));
                                miVar.setCursorWidth(1.5f);
                                miVar.A(etb.q6, atbVar);
                                if (str != null) {
                                    miVar.setText(str);
                                    miVar.setSelection(str.length());
                                }
                                miVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gg
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        mi miVar2 = mi.this;
                                        String trim = miVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : ij.a.matcher(trim.trim()).matches())) {
                                            gl.A3(miVar2);
                                            return true;
                                        }
                                        vhcVar.a(trim);
                                        hd hdVar2 = hdVarArr[0];
                                        if (hdVar2 != null) {
                                            hdVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i, atbVar)));
                                ytb K = cub.K(0.06f, i);
                                miVar.setBackground(b0);
                                cub.j(miVar, b0, K, null, atbVar);
                                LinearLayout i2 = nm9.i(context, 1);
                                i2.addView(miVar, vxe.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i3 = r3d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    r3d r3dVar = new r3d(context, atbVar);
                                    r3dVar.setWebPage(webPage);
                                    i2.addView(r3dVar, vxe.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(i2);
                                hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                                alertDialog$Builder.j(ue6.M0(2131751311, null), new o(miVar, vhcVar, (byte) 8));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new ag((byte) 7));
                                if (f72Var != null) {
                                    alertDialog$Builder.h(ue6.M0(2131751555, null), new m0(f72Var, (byte) 14));
                                }
                                hdVarArr[0] = hdVar;
                                hdVar.k0 = false;
                                hdVar.setOnDismissListener(new o1(miVar, (byte) 2));
                                hdVarArr[0].setOnShowListener(new hg(miVar, b));
                                hdVarArr[0].show();
                                TextView textView = (TextView) hdVarArr[0].c(-3);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, null);
                                }
                            }

                            public static void e(TextView textView, pu7 pu7Var, ki kiVar, li liVar) {
                                int value = pu7Var.getValue();
                                int value2 = kiVar.getValue();
                                int value3 = liVar.getValue();
                                Calendar calendar = Calendar.getInstance();
                                long currentTimeMillis = System.currentTimeMillis();
                                calendar.setTimeInMillis(currentTimeMillis);
                                calendar.add(6, value);
                                calendar.set(11, value2);
                                calendar.set(12, value3);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
                                int i = timeInMillis / 86400;
                                int i2 = (timeInMillis % 86400) / 3600;
                                int i3 = (timeInMillis % 3600) / 60;
                                textView.setText(ue6.a0(null, null, 2131746888, ue6.a0(null, null, 2131746887, i > 0 ? ue6.G(i, "Days", new Object[0]) : "", i2 > 0 ? ue6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? ue6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                hd hdVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = ue6.M0(R.string.AppName, null);
                                hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 2;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        hdVar.U = ue6.M0(2131748501, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        hdVar.U = ue6.M0(2131746306, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        hdVar.U = ue6.M0(2131751705, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            hdVar.U = ue6.M0(2131749135, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        hdVar.U = ue6.M0(2131743370, null);
                                        break;
                                    case "PEER_FLOOD":
                                        hdVar.U = ue6.M0(2131747844, null);
                                        alertDialog$Builder.g(ue6.M0(2131748074, null), new h6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            hdVar.U = ue6.M0(2131749133, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131752226, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            hdVar.U = ue6.M0(2131754470, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        hdVar.U = ue6.M0(2131742387, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        hdVar.U = ue6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            hdVar.U = ue6.M0(2131749136, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131752229, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            hdVar.U = ue6.M0(2131749134, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        hdVar.S = ue6.M0(2131752240, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            hdVar.U = ue6.M0(2131752241, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131752242, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        hdVar.S = ue6.M0(2131752240, null);
                                        hdVar.U = ue6.M0(2131743399, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            hdVar.U = ue6.M0(2131749132, null);
                                            break;
                                        } else {
                                            hdVar.U = ue6.M0(2131752225, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        hdVar.U = ue6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                hdVar.U = ue6.M0(2131748855, null);
                                                break;
                                            } else {
                                                hdVar.U = ue6.M0(2131748858, null);
                                                break;
                                            }
                                        } else {
                                            hdVar.U = ue6.M0(2131748857, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        hdVar.S = ue6.M0(2131742945, null);
                                        hdVar.U = ue6.M0(2131743015, null);
                                        break;
                                    default:
                                        hdVar.U = ue6.M0(2131751062, null) + "\n" + tL_error.text;
                                        break;
                                }
                                m00.u(null, 2131747545, alertDialog$Builder, null);
                            }

                            public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
                                TLRPC.User user;
                                if (tL_messages_invitedUsers == null || tL_messages_invitedUsers.missing_invitees.isEmpty() || chat == null) {
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
                                int size = arrayList4.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                                    i2++;
                                    TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                                    if (tL_messages_invitedUsers.updates != null) {
                                        for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                                            user = tL_messages_invitedUsers.updates.users.get(i3);
                                            if (user.id == tL_missingInvitee2.user_id) {
                                                break;
                                            }
                                        }
                                    }
                                    user = null;
                                    if (user == null) {
                                        user = fg7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                                    }
                                    if (user != null) {
                                        arrayList.add(user);
                                        if (tL_missingInvitee2.premium_required_for_pm) {
                                            arrayList2.add(Long.valueOf(user.id));
                                        }
                                        if (tL_missingInvitee2.premium_would_allow_invite) {
                                            arrayList3.add(Long.valueOf(user.id));
                                        }
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    return;
                                }
                                gl.e3(new va7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static hd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, vhc vhcVar, atb atbVar, boolean z) {
                                if (activity == null) {
                                    vhcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
                                byte b2 = 1;
                                vh2[] vh2VarArr = new vh2[1];
                                boolean[] zArr = {false};
                                wb wbVar = new wb(activity, (byte) 10);
                                or7.i(wbVar);
                                cub.X(wbVar, etb.j5, atbVar);
                                wbVar.setTextSize(1, 16.0f);
                                wbVar.setGravity((ue6.a0 ? 5 : 3) | 48);
                                wbVar.setText(charSequence);
                                rh rhVar = new rh(activity, vh2VarArr, b2);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.H = (byte) 6;
                                alertDialog$Builder.n(rhVar);
                                TextView textView = new TextView(activity);
                                nf4.x(textView, etb.E8, atbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                rhVar.addView(textView, vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                rhVar.addView(wbVar, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    vh2 vh2Var = new vh2(1, atbVar, activity);
                                    vh2VarArr[0] = vh2Var;
                                    int i = etb.i6;
                                    rf0 f0 = etb.f0(etb.v0(i, atbVar), 7, gl.M(12.0f));
                                    ytb M = cub.M(i);
                                    vh2Var.setBackground(f0);
                                    cub.j(vh2Var, f0, null, M, atbVar);
                                    vh2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (ue6.a0 ? 5 : 3) | 16;
                                    vh2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    vh2VarArr[0].e(charSequence2, "", false, false, false);
                                    vh2VarArr[0].setPadding(ue6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), ue6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                                    rhVar.addView(vh2VarArr[0], vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    vh2VarArr[0].setOnClickListener(new ce(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new de(b, vhcVar, zArr));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                if (z) {
                                    hdVar.Y0 = true;
                                }
                                hdVar.show();
                                return hdVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = pu7Var.getValue();
                                int value2 = pu7Var2.getValue();
                                int value3 = pu7Var3.getValue();
                                Calendar calendar = Calendar.getInstance();
                                long currentTimeMillis = System.currentTimeMillis();
                                calendar.setTimeInMillis(currentTimeMillis);
                                int i6 = calendar.get(1);
                                calendar.get(6);
                                if (j2 > 0) {
                                    i2 = i6;
                                    calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
                                    calendar.set(11, 23);
                                    calendar.set(12, 59);
                                    calendar.set(13, 59);
                                    calendar.set(14, 0);
                                    j3 = currentTimeMillis;
                                    i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
                                    j4 = calendar.getTimeInMillis();
                                    i4 = 23;
                                    i5 = 59;
                                } else {
                                    j3 = currentTimeMillis;
                                    i2 = i6;
                                    j4 = j2;
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 0;
                                }
                                int i7 = i5;
                                long millis = j > 0 ? TimeUnit.SECONDS.toMillis(j) : 60000L;
                                long j5 = j3 + millis;
                                calendar.setTimeInMillis(j5);
                                int i8 = calendar.get(11);
                                int i9 = calendar.get(12);
                                long j6 = j4;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                calendar.add(6, value);
                                calendar.set(11, value2);
                                calendar.set(12, value3);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                long timeInMillis = calendar.getTimeInMillis();
                                pu7Var.setMinValue(0);
                                if (j6 > 0) {
                                    pu7Var.setMaxValue(i3);
                                }
                                int value4 = pu7Var.getValue();
                                pu7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    pu7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = pu7Var2.getValue();
                                pu7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    pu7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = pu7Var3.getValue();
                                if (timeInMillis <= j5) {
                                    calendar.setTimeInMillis(j5);
                                } else if (j6 > 0 && timeInMillis > j6) {
                                    calendar.setTimeInMillis(j6);
                                }
                                int i10 = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                calendar.add(6, value4);
                                calendar.set(11, value5);
                                calendar.set(12, value6);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                long timeInMillis2 = calendar.getTimeInMillis();
                                if (textView != null) {
                                    textView.setText(ue6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = ue6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? ue6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? ue6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : ue6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(ue6.a0("VoipChannelScheduleInfo", null, 2131743102, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(ue6.a0("VoipGroupScheduleInfo", null, 2131742981, objArr2));
                                    }
                                } else {
                                    z = true;
                                    z2 = false;
                                }
                                return timeInMillis - j3 > millis ? z : z2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
                            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
                            /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r0v37, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
                            /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                            /* JADX WARN: Type inference failed for: r14v15 */
                            /* JADX WARN: Type inference failed for: r14v6, types: [atb, ed, java.lang.String] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [vh2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [vh2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [vh2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final oi7 oi7Var, atb atbVar) {
                                long j2;
                                boolean z2;
                                String str;
                                String M0;
                                ?? r9;
                                ?? r14;
                                TextView textView;
                                String str2;
                                if (eVar.getParentActivity() == null) {
                                    return;
                                }
                                final k5 accountInstance = eVar.getAccountInstance();
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, atbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = fg7.s1(eVar.getCurrentAccount()).X3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!rw6.w("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        hd hdVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            hdVar.S = ue6.a0("BlockUserTitle", null, 2131753670, rgc.k(user, true));
                                            hdVar.U = gl.T2(ue6.a0("BlockUserAlert", null, 2131753676, rgc.k(user, true)));
                                            String M02 = ue6.M0(2131753678, null);
                                            int i2 = 2;
                                            r9 = new vh2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    vh2 vh2Var = new vh2(i, atbVar, eVar.getParentActivity());
                                                    r9[i4] = vh2Var;
                                                    vh2Var.setBackgroundDrawable(etb.L0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(ue6.M0(2131751459, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(ue6.a0("DeleteThisChat", null, 2131751439, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], vxe.o(-1, -2));
                                                    r9[i4].setOnClickListener(new ie(r9, b));
                                                } else {
                                                    str2 = M02;
                                                }
                                                i4++;
                                                M02 = str2;
                                                i = 1;
                                                i2 = 2;
                                                i3 = 0;
                                            }
                                            alertDialog$Builder.n(linearLayout);
                                            M0 = M02;
                                            r14 = 0;
                                        } else {
                                            if (chat == null || !z) {
                                                str = null;
                                                str = null;
                                                hdVar.S = ue6.M0(2131745914, null);
                                                if (!ae2.T(chat) || chat.megagroup) {
                                                    hdVar.U = ue6.M0(2131745918, null);
                                                } else {
                                                    hdVar.U = ue6.M0(2131745919, null);
                                                }
                                            } else {
                                                hdVar.S = ue6.M0(2131745903, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        hdVar.U = gl.T2(ue6.a0("ReportUnrelatedGroupText", null, 2131745902, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                hdVar.U = ue6.M0(2131745901, null);
                                            }
                                            M0 = ue6.M0(2131745944, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final vh2[] vh2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new ed() { // from class: je
                                            @Override // ed
                                            public final void r(hd hdVar2, int i5) {
                                                vh2 vh2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    fg7.s1(k5Var.a).u(user2.id);
                                                }
                                                vh2[] vh2VarArr2 = vh2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (vh2VarArr2 == null || ((vh2Var2 = vh2VarArr2[0]) != null && vh2Var2.b())) {
                                                    fg7.s1(k5Var.a).z4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                oi7 oi7Var2 = oi7Var;
                                                if (vh2VarArr2 != null && !vh2VarArr2[1].b()) {
                                                    oi7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    fg7.s1(k5Var.a).V(0, j4, false);
                                                } else if (ae2.r0(chat2)) {
                                                    fg7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    fg7.s1(i6).d0(-j4, fg7.s1(i6).X1(Long.valueOf(dgc.h(i6).e())));
                                                }
                                                oi7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(ue6.M0(2131752562, r14), r14);
                                        eVar.showDialog(hdVar);
                                        textView = (TextView) hdVar.c(-1);
                                        if (textView == null) {
                                            cub.X(textView, etb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                hd hdVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final vh2[] vh2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new ed() { // from class: je
                                    @Override // ed
                                    public final void r(hd hdVar22, int i5) {
                                        vh2 vh2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            fg7.s1(k5Var.a).u(user2.id);
                                        }
                                        vh2[] vh2VarArr22 = vh2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (vh2VarArr22 == null || ((vh2Var2 = vh2VarArr22[0]) != null && vh2Var2.b())) {
                                            fg7.s1(k5Var.a).z4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        oi7 oi7Var2 = oi7Var;
                                        if (vh2VarArr22 != null && !vh2VarArr22[1].b()) {
                                            oi7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            fg7.s1(k5Var.a).V(0, j4, false);
                                        } else if (ae2.r0(chat2)) {
                                            fg7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            fg7.s1(i6).d0(-j4, fg7.s1(i6).X1(Long.valueOf(dgc.h(i6).e())));
                                        }
                                        oi7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(ue6.M0(2131752562, r14), r14);
                                eVar.showDialog(hdVar2);
                                textView = (TextView) hdVar2.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!bh3.y(j) || (M0 = fg7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || ae2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = fg7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = vi7.a0(i).F0(M0.id, ae2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, ue6.M0(2131745017, null)).o();
                                return true;
                            }

                            public static void h0(ov1 ov1Var, z77 z77Var, long j, atb atbVar, vm1 vm1Var) {
                                if (ov1Var.getParentActivity() == null || z77Var == null) {
                                    return;
                                }
                                k5 accountInstance = ov1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? fg7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? fg7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, ov1Var.getParentActivity());
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.Q0 = false;
                                hdVar.O = new o1(vm1Var, (byte) 3);
                                hdVar.S = ue6.M0(2131753677, null);
                                byte b = 1;
                                if (X1 != null) {
                                    hdVar.U = gl.T2(ue6.a0("BlockUserReplyAlert", null, 2131753671, rgc.k(X1, true)));
                                } else {
                                    hdVar.U = gl.T2(ue6.a0("BlockUserReplyAlert", null, 2131753671, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(ov1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                vh2[] vh2VarArr = {new vh2(1, atbVar, ov1Var.getParentActivity())};
                                vh2VarArr[0].setBackgroundDrawable(etb.L0(false));
                                vh2VarArr[0].setTag(0);
                                vh2VarArr[0].e(ue6.M0(2131751459, null), "", true, false, false);
                                vh2VarArr[0].setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                linearLayout.addView(vh2VarArr[0], vxe.o(-1, -2));
                                vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(ue6.M0(2131753680, null), new jh(X1, accountInstance, ov1Var, M0, z77Var, vh2VarArr, atbVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                ov1Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, null);
                                }
                            }

                            public static hd i(Activity activity, ej ejVar) {
                                if (dgc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                hd hdVar = alertDialog$Builder.a;
                                tc tcVar = hdVar.M0;
                                hd[] hdVarArr = new hd[1];
                                LinearLayout l = nf4.l(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        hdVar.S = ue6.M0(2131745386, null);
                                        alertDialog$Builder.n(l);
                                        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
                                        hdVarArr[0] = hdVar;
                                        return hdVar;
                                    }
                                    if (dgc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = dgc.h(i).f();
                                        bc0 bc0Var = l5Var.e;
                                        bc0Var.q(f);
                                        l5Var.a.l(pw2.m(0, f.first_name, f.last_name), false);
                                        ne0 ne0Var = l5Var.c;
                                        ne0Var.getImageReceiver().d = i;
                                        ne0Var.g(f, bc0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(etb.L0(false));
                                        l.addView(l5Var, vxe.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(hdVarArr, tcVar, ejVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                yx0 h = nm9.h(1, null, context, false);
                                LinearLayout i2 = nm9.i(context, 1);
                                i2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                i2.addView(frameLayout, vxe.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, vxe.e(-1, -1, 17));
                                int M = gl.M(80.0f);
                                int i3 = etb.Fi;
                                ShapeDrawable K = etb.K(M, etb.w0(null, i3, false));
                                ytb M2 = cub.M(i3);
                                frameLayout2.setBackground(K);
                                cub.j(frameLayout2, K, M2, null, null);
                                frameLayout.addView(frameLayout2, vxe.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i4 = etb.G6;
                                nf4.x(textView, i4, null, 1, 20.0f);
                                textView.setText(ue6.M0(2131752597, null));
                                textView.setGravity(17);
                                TextView m = zo8.m(i2, textView, vxe.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                cub.X(m, i4, null);
                                m.setTextSize(1, 14.0f);
                                nm9.q(null, null, 2131752598, new Object[]{bh3.k(i, j)}, m);
                                m.setGravity(17);
                                i2.addView(m, vxe.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                o51 o51Var = new o51(null, context, true);
                                o51Var.i(ue6.M0(2131752599, null), false, true);
                                i2.addView(o51Var, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                h.N = i2;
                                o51Var.setOnClickListener(new ih(i, o51Var, h, j));
                                h.G();
                                h.show();
                            }

                            public static hd j(Context context, atb atbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                                String M0 = ue6.M0(2131754228, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = M0;
                                int i = etb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, etb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(ue6.M0(2131747014, null), new pg(context, (byte) 0));
                                alertDialog$Builder.g(ue6.M0(2131751729, null), null);
                                return hdVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = ue6.M0(R.string.AppName, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.a0("FloodWaitTime", null, 2131750638, G);
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                eVar.showDialog(hdVar, true, null);
                            }

                            public static void k(Context context, atb atbVar, gj gjVar) {
                                int w0;
                                int w02;
                                int w03;
                                int w04;
                                int w05;
                                if (context == null) {
                                    return;
                                }
                                boolean z = false;
                                int i = etb.j5;
                                if (atbVar != null) {
                                    w0 = atbVar.g(i);
                                    w02 = atbVar.g(etb.h5);
                                    atbVar.g(etb.Aj);
                                    atbVar.g(etb.Ej);
                                    atbVar.g(etb.E8);
                                    atbVar.g(etb.G8);
                                    atbVar.g(etb.i6);
                                    w03 = atbVar.g(etb.Ji);
                                    w04 = atbVar.g(etb.Fi);
                                    w05 = atbVar.g(etb.Hi);
                                } else {
                                    w0 = etb.w0(null, i, false);
                                    w02 = etb.w0(null, etb.h5, false);
                                    etb.w0(null, etb.Aj, false);
                                    etb.w0(null, etb.Ej, false);
                                    etb.w0(null, etb.E8, false);
                                    etb.w0(null, etb.G8, false);
                                    etb.w0(null, etb.i6, false);
                                    w03 = etb.w0(null, etb.Ji, false);
                                    w04 = etb.w0(null, etb.Fi, false);
                                    w05 = etb.w0(null, etb.Hi, false);
                                }
                                int i2 = w04;
                                int i3 = w05;
                                int i4 = w02;
                                int i5 = w03;
                                sed sedVar = new sed(context, atbVar);
                                ((yx0) sedVar.a).u0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                pi piVar = new pi(context, atbVar, iArr);
                                piVar.setMinValue(0);
                                piVar.setMaxValue(16);
                                piVar.setTextColor(w0);
                                piVar.setValue(0);
                                byte b = 0;
                                piVar.setFormatter(new og(iArr, b));
                                qi qiVar = new qi(context, piVar, b);
                                boolean z2 = true;
                                qiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                qiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(ue6.M0(2131753862, null));
                                textView.setTextColor(w0);
                                et2.s(textView, 1, 20.0f);
                                frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                qiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                ri riVar = new ri(context, z2, z2, z, (byte) 0);
                                linearLayout.addView(piVar, vxe.l(1.0f, 0, or7.s4));
                                riVar.setPadding(0, 0, 0, 0);
                                riVar.setGravity(17);
                                riVar.setTextColor(i5);
                                riVar.setTextSize(gl.M(14.0f));
                                riVar.setTypeface(gl.o());
                                int M = gl.M(8.0f);
                                riVar.setBackgroundDrawable(etb.i0(M, M, M, M, i2, i3, i3));
                                qiVar.addView(riVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                riVar.setText(ue6.M0(2131751391, null));
                                piVar.setOnValueChangedListener(new m0(riVar, (byte) 15));
                                riVar.setOnClickListener(new bg((Object) iArr, (Object) piVar, (Object) gjVar, (Object) sedVar, (byte) 1));
                                yx0 yx0Var = (yx0) sedVar.a;
                                yx0Var.N = qiVar;
                                yx0Var.show();
                                yx0Var.o0(i4);
                                yx0Var.H(i4);
                            }

                            public static void k0(Context context, atb atbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = fg7.s1(i).b2(j);
                                LinearLayout i2 = nm9.i(context, 1);
                                i2.addView(new xya(context, starGift, b2), vxe.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                cub.X(textView, etb.j5, atbVar);
                                textView.setTextSize(1, 16.0f);
                                nm9.q(null, null, 2131749357, new Object[]{bh3.G(null, null, b2)}, textView);
                                i2.addView(textView, vxe.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                                alertDialog$Builder.n(i2);
                                alertDialog$Builder.j(ue6.M0(2131749358, null), new sd(runnable, (byte) 1));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.o();
                            }

                            public static sed l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, vhc vhcVar, Runnable runnable, boolean z, boolean z2, atb atbVar) {
                                if (context == null) {
                                    return null;
                                }
                                sed sedVar = new sed(context, atbVar);
                                byte b = 0;
                                ((yx0) sedVar.a).u0 = false;
                                pu7 pu7Var = new pu7(context, atbVar);
                                pu7Var.setTextOffset(gl.M(10.0f));
                                pu7Var.setItemCount(5);
                                pu7 pu7Var2 = new pu7(context, atbVar);
                                pu7Var2.setItemCount(5);
                                pu7Var2.setTextOffset(-gl.M(10.0f));
                                pu7 pu7Var3 = new pu7(context, atbVar);
                                pu7Var3.setItemCount(5);
                                pu7Var3.setTextOffset(-gl.M(24.0f));
                                hi hiVar = new hi(context, pu7Var, pu7Var2, pu7Var3);
                                hiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                hiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
                                frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                hiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                wd wdVar = new wd(pu7Var3, i5, pu7Var, pu7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                ii iiVar = new ii(context);
                                linearLayout.addView(pu7Var, vxe.l(0.25f, 0, or7.s4));
                                pu7Var.setMinValue(1);
                                pu7Var.setMaxValue(31);
                                pu7Var.setWrapSelectorWheel(false);
                                pu7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(wdVar, (byte) 9);
                                pu7Var.setOnScrollListener(m0Var);
                                pu7Var2.setMinValue(0);
                                pu7Var2.setMaxValue(11);
                                pu7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                pu7Var2.setFormatter(new e((byte) 17));
                                pu7Var2.setOnScrollListener(m0Var);
                                pu7Var3.setMinValue(i);
                                pu7Var3.setMaxValue(i5);
                                pu7Var3.setWrapSelectorWheel(false);
                                pu7Var3.setFormatter(new xd(i5, b));
                                linearLayout.addView(pu7Var3, vxe.l(0.25f, 0, or7.s4));
                                pu7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    pu7Var.setValue(tL_birthday.day);
                                    pu7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        pu7Var3.setValue(tL_birthday.year);
                                    } else {
                                        pu7Var3.setValue(i5);
                                    }
                                } else {
                                    pu7Var.setValue(calendar.get(5));
                                    pu7Var2.setValue(calendar.get(2));
                                    pu7Var3.setValue(i5);
                                }
                                wdVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    t96 t96Var = new t96(context, null);
                                    t96Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                    t96Var.setTextSize(1, 13.0f);
                                    cub.X(t96Var, etb.q5, atbVar);
                                    cub.G(t96Var, etb.Xc, atbVar);
                                    t96Var.setGravity(17);
                                    frameLayout2.addView(t96Var, vxe.e(-2, -2, 17));
                                    hiVar.addView(frameLayout2, vxe.o(-1, -2));
                                    int i6 = dgc.t0;
                                    yd ydVar = new yd(i6, t96Var, b);
                                    ydVar.run();
                                    or7.f(i6).h(frameLayout2, or7.k0, new wf2(ydVar, (byte) 3));
                                    pw2.r(i6).D(false);
                                }
                                if (z) {
                                    o51 o51Var = new o51(atbVar, context, false);
                                    o51Var.i(ue6.M0(2131751627, null), false, true);
                                    o51Var.setOnClickListener(new zd(pu7Var3, i5, wdVar, b));
                                    hiVar.addView(o51Var, vxe.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                iiVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                iiVar.setGravity(17);
                                cub.X(iiVar, etb.Ji, atbVar);
                                iiVar.setTextSize(1, 14.0f);
                                iiVar.setTypeface(gl.o());
                                iiVar.setText(str2);
                                int M = gl.M(24.0f);
                                int i7 = etb.Fi;
                                int v0 = etb.v0(i7, atbVar);
                                int i8 = etb.Hi;
                                int v02 = etb.v0(i8, atbVar);
                                rf0 i0 = etb.i0(M, M, M, M, v0, v02, v02);
                                ytb M2 = cub.M(i7);
                                ytb M3 = cub.M(i8);
                                iiVar.setBackground(i0);
                                cub.j(iiVar, i0, M2, M3, atbVar);
                                g4f.b(iiVar, 0.02f, 1.2f);
                                hiVar.addView(iiVar, vxe.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                iiVar.setOnClickListener(new ae(pu7Var, pu7Var2, pu7Var3, i5, sedVar, vhcVar));
                                if (z2) {
                                    o51 o51Var2 = new o51(atbVar, context, false);
                                    o51Var2.i(ue6.M0(2131753700, null), false, true);
                                    o51Var2.f();
                                    o51Var2.setOnClickListener(new t(sedVar, vhcVar, (byte) 12));
                                    hiVar.addView(o51Var2, vxe.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((yx0) sedVar.a).N = hiVar;
                                return sedVar;
                            }

                            public static void l0(Context context, atb atbVar, String str, boolean z, final ohc ohcVar) {
                                if (gl.D1(context)) {
                                    final byte b = 1;
                                    final hd[] hdVarArr = new hd[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                                    String M0 = ue6.M0(2131747493, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = etb.j5;
                                    cub.X(textView, i, atbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
                                    ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i, atbVar)));
                                    ytb K = cub.K(0.06f, i);
                                    textView.setBackground(b0);
                                    cub.j(textView, b0, K, null, atbVar);
                                    final vh2 vh2Var = new vh2(1, atbVar, context);
                                    vh2Var.setMultiline(true);
                                    vh2Var.getTextView().getLayoutParams().width = -1;
                                    vh2Var.getTextView().setSingleLine(false);
                                    vh2Var.getTextView().setMaxLines(3);
                                    vh2Var.getTextView().setTextSize(1, 16.0f);
                                    vh2Var.e(ue6.M0(z ? 2131752850 : 2131752849, null), "", false, false, false);
                                    vh2Var.setOnClickListener(new pd(vh2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, vxe.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(vh2Var, vxe.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                                    alertDialog$Builder.j(ue6.M0(2131747531, null), new ed() { // from class: qd
                                        @Override // ed
                                        public final void r(hd hdVar2, int i2) {
                                            byte b3 = b2;
                                            hd[] hdVarArr2 = hdVarArr;
                                            vh2 vh2Var2 = vh2Var;
                                            ohc ohcVar2 = ohcVar;
                                            switch (b3) {
                                                case 0:
                                                    ohcVar2.a(Boolean.TRUE, Boolean.valueOf(vh2Var2.b()));
                                                    hd hdVar3 = hdVarArr2[0];
                                                    if (hdVar3 != null) {
                                                        hdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ohcVar2.a(Boolean.FALSE, Boolean.valueOf(vh2Var2.b()));
                                                    hd hdVar4 = hdVarArr2[0];
                                                    if (hdVar4 != null) {
                                                        hdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), new ed() { // from class: qd
                                        @Override // ed
                                        public final void r(hd hdVar2, int i2) {
                                            byte b3 = b;
                                            hd[] hdVarArr2 = hdVarArr;
                                            vh2 vh2Var2 = vh2Var;
                                            ohc ohcVar2 = ohcVar;
                                            switch (b3) {
                                                case 0:
                                                    ohcVar2.a(Boolean.TRUE, Boolean.valueOf(vh2Var2.b()));
                                                    hd hdVar3 = hdVarArr2[0];
                                                    if (hdVar3 != null) {
                                                        hdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ohcVar2.a(Boolean.FALSE, Boolean.valueOf(vh2Var2.b()));
                                                    hd hdVar4 = hdVarArr2[0];
                                                    if (hdVar4 != null) {
                                                        hdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    hdVarArr[0] = alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0100  */
                            /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x0160  */
                            /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
                            /* JADX WARN: Removed duplicated region for block: B:35:0x0182  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
                            /* JADX WARN: Removed duplicated region for block: B:44:0x01cd  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x020c  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
                            /* JADX WARN: Removed duplicated region for block: B:57:0x0265  */
                            /* JADX WARN: Removed duplicated region for block: B:58:0x021f  */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x0211  */
                            /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
                            /* JADX WARN: Removed duplicated region for block: B:64:0x015c  */
                            /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
                            /* JADX WARN: Type inference failed for: r8v7 */
                            /* JADX WARN: Type inference failed for: r8v8, types: [atb, ed, java.lang.String] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                vh2[] vh2VarArr;
                                vh2 vh2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                vh2[] vh2VarArr2 = new vh2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                cj cjVar = new cj(context, null);
                                or7.i(cjVar);
                                cub.X(cjVar, etb.j5, null);
                                cub.G(cjVar, etb.Xc, null);
                                cjVar.setTextSize(1, 16.0f);
                                cjVar.setGravity((ue6.a0 ? 5 : 3) | 48);
                                dj djVar = new dj(context, vh2VarArr2);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.H = (byte) 6;
                                alertDialog$Builder.n(djVar);
                                bc0 bc0Var = new bc0((atb) null);
                                bc0Var.s(gl.M(18.0f));
                                ne0 ne0Var = new ne0(context);
                                ne0Var.setRoundRadius(gl.M(20.0f));
                                djVar.addView(ne0Var, vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                era eraVar = new era(context);
                                cub.W(eraVar, etb.E8, null);
                                eraVar.setTextSize(20);
                                eraVar.setTypeface(gl.o());
                                eraVar.setGravity((ue6.a0 ? 5 : 3) | 16);
                                eraVar.setEllipsizeByGradient(true);
                                eraVar.l(user.first_name, false);
                                if (user.scam) {
                                    eraVar.i(etb.f1);
                                } else if (user.fake) {
                                    eraVar.i(etb.g1);
                                } else if (user.verified) {
                                    Drawable e = m00.e(context, R.drawable.verified_area);
                                    int i = etb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    cub.x(eraVar, e, i, null, mode);
                                    Drawable e2 = m00.e(context, R.drawable.verified_check);
                                    vh2VarArr = vh2VarArr2;
                                    cub.x(eraVar, e2, etb.A9, null, mode);
                                    eraVar.i(new co2(e, e2));
                                    TextView textView = new TextView(context);
                                    cub.X(textView, etb.m5, null);
                                    byte b = 1;
                                    zo8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!ue6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new rd(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(ue6.M0(2131748078, null).concat("  "));
                                    zn2 zn2Var = new zn2(R.drawable.attach_arrow_right, 0);
                                    zn2Var.n = 1;
                                    zn2Var.c(gl.M(10.0f));
                                    valueOf.setSpan(zn2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = ue6.a0;
                                    djVar.addView(eraVar, vxe.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = ue6.a0;
                                    djVar.addView(textView, vxe.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    djVar.addView(cjVar, vxe.d(-2, -2.0f, (!ue6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    vh2Var = new vh2(1, eVar.getResourceProvider(), context);
                                    vh2VarArr[0] = vh2Var;
                                    if (!vh2Var.I) {
                                        hf1 hf1Var = vh2Var.c;
                                        hf1Var.setLines(3);
                                        hf1Var.setMaxLines(3);
                                        hf1Var.setSingleLine(false);
                                    }
                                    vh2VarArr[0].setBackgroundDrawable(etb.L0(false));
                                    vh2VarArr[0].e(gl.T2(ue6.a0(null, null, 2131747494, rgc.r(user))), "", true, false, false);
                                    vh2VarArr[0].setPadding(!ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, !ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                    vh2VarArr[0].c(true, false);
                                    djVar.addView(vh2VarArr[0], vxe.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    vh2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                    if (rgc.B(user)) {
                                        r8 = 0;
                                        bc0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        bc0Var.q(user);
                                        ne0Var.g(user, bc0Var);
                                    } else {
                                        bc0Var.p = 0.8f;
                                        bc0Var.f(12);
                                        r8 = 0;
                                        ne0Var.n(null, null, bc0Var, user);
                                    }
                                    alertDialog$Builder.j(ue6.M0(2131744559, r8), new sd(runnable, (byte) 2));
                                    alertDialog$Builder.g(ue6.M0(2131752562, r8), r8);
                                    eVar.showDialog(hdVar);
                                    cjVar.setText(gl.O2(ue6.M0(2131752869, r8), -1, 0, new ud(hdVar, context, (byte) 1), r8));
                                }
                                vh2VarArr = vh2VarArr2;
                                TextView textView2 = new TextView(context);
                                cub.X(textView2, etb.m5, null);
                                byte b2 = 1;
                                zo8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!ue6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new rd(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(ue6.M0(2131748078, null).concat("  "));
                                zn2 zn2Var2 = new zn2(R.drawable.attach_arrow_right, 0);
                                zn2Var2.n = 1;
                                zn2Var2.c(gl.M(10.0f));
                                valueOf2.setSpan(zn2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = ue6.a0;
                                djVar.addView(eraVar, vxe.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = ue6.a0;
                                djVar.addView(textView2, vxe.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                djVar.addView(cjVar, vxe.d(-2, -2.0f, (!ue6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                vh2Var = new vh2(1, eVar.getResourceProvider(), context);
                                vh2VarArr[0] = vh2Var;
                                if (!vh2Var.I) {
                                }
                                vh2VarArr[0].setBackgroundDrawable(etb.L0(false));
                                vh2VarArr[0].e(gl.T2(ue6.a0(null, null, 2131747494, rgc.r(user))), "", true, false, false);
                                vh2VarArr[0].setPadding(!ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, !ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                vh2VarArr[0].c(true, false);
                                djVar.addView(vh2VarArr[0], vxe.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                vh2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                if (rgc.B(user)) {
                                }
                                alertDialog$Builder.j(ue6.M0(2131744559, r8), new sd(runnable, (byte) 2));
                                alertDialog$Builder.g(ue6.M0(2131752562, r8), r8);
                                eVar.showDialog(hdVar);
                                cjVar.setText(gl.O2(ue6.M0(2131752869, r8), -1, 0, new ud(hdVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, x01 x01Var, TLRPC.WebPage webPage, atb atbVar) {
                                if (gl.D1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (y01.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        y01.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), x01Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = y01.d(str, z);
                                    uf2 uf2Var = new uf2(context, str, j, z2, x01Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                                    String M0 = ue6.M0(2131747493, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = etb.j5;
                                    cub.X(textView, i, atbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
                                    ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i, atbVar)));
                                    ytb K = cub.K(0.06f, i);
                                    textView.setBackground(b0);
                                    cub.j(textView, b0, K, null, atbVar);
                                    LinearLayout i2 = nm9.i(context, 1);
                                    i2.addView(textView, vxe.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i3 = r3d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        r3d r3dVar = new r3d(context, atbVar);
                                        r3dVar.setWebPage(webPage);
                                        i2.addView(r3dVar, vxe.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(i2);
                                    hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                                    alertDialog$Builder.j(ue6.M0(2131747531, null), new m0(uf2Var, (byte) 16));
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [atb, ed, java.lang.String] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                yi yiVar = new yi(context, null);
                                or7.i(yiVar);
                                cub.X(yiVar, etb.j5, null);
                                cub.G(yiVar, etb.Xc, null);
                                yiVar.setTextSize(1, 16.0f);
                                yiVar.setGravity((ue6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                bc0 bc0Var = new bc0((atb) null);
                                bc0Var.s(gl.M(18.0f));
                                ne0 ne0Var = new ne0(context);
                                ne0Var.setRoundRadius(gl.M(20.0f));
                                frameLayout.addView(ne0Var, vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                era eraVar = new era(context);
                                cub.W(eraVar, etb.E8, null);
                                eraVar.setTextSize(20);
                                eraVar.setTypeface(gl.o());
                                eraVar.setGravity((ue6.a0 ? 5 : 3) | 16);
                                eraVar.setEllipsizeByGradient(true);
                                eraVar.l(user.first_name, false);
                                if (user.scam) {
                                    eraVar.i(etb.f1);
                                } else if (user.fake) {
                                    eraVar.i(etb.g1);
                                } else if (user.verified) {
                                    Drawable e = m00.e(context, R.drawable.verified_area);
                                    int i = etb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    cub.x(eraVar, e, i, null, mode);
                                    Drawable e2 = m00.e(context, R.drawable.verified_check);
                                    cub.x(eraVar, e2, etb.A9, null, mode);
                                    eraVar.i(new co2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                cub.X(textView, etb.m5, null);
                                zo8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new rd(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(ue6.M0(2131748078, null).concat("  "));
                                zn2 zn2Var = new zn2(R.drawable.attach_arrow_right, 0);
                                zn2Var.n = 1;
                                zn2Var.c(gl.M(10.0f));
                                valueOf.setSpan(zn2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = ue6.a0;
                                frameLayout.addView(eraVar, vxe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = ue6.a0;
                                frameLayout.addView(textView, vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(yiVar, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (rgc.B(user)) {
                                    bc0Var.p = 0.8f;
                                    bc0Var.f(12);
                                    r5 = 0;
                                    ne0Var.n(null, null, bc0Var, user);
                                } else {
                                    r5 = 0;
                                    bc0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    bc0Var.q(user);
                                    ne0Var.g(user, bc0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(ue6.M0(2131744559, r5), new sd(runnable, b));
                                alertDialog$Builder.g(ue6.M0(2131752562, r5), r5);
                                eVar.showDialog(hdVar, false, new td(runnable2, b));
                                yiVar.setText(gl.O2(ue6.M0(2131752869, r5), -1, 0, new ud(hdVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static sed o(Activity activity, oi7 oi7Var, atb atbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                sed sedVar = new sed(activity, atbVar);
                                ((yx0) sedVar.a).u0 = false;
                                pu7 pu7Var = new pu7(activity, atbVar);
                                pu7Var.setTextOffset(gl.M(10.0f));
                                pu7Var.setItemCount(5);
                                pu7 pu7Var2 = new pu7(activity, atbVar);
                                pu7Var2.setItemCount(5);
                                pu7Var2.setTextOffset(-gl.M(10.0f));
                                pu7 pu7Var3 = new pu7(activity, atbVar);
                                pu7Var3.setItemCount(5);
                                pu7Var3.setTextOffset(-gl.M(24.0f));
                                zh zhVar = new zh(activity, pu7Var, pu7Var2, pu7Var3, (byte) 6);
                                zhVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                zhVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(ue6.M0(2131752089, null));
                                nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
                                frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                wb wbVar = new wb(activity, (byte) 7);
                                linearLayout.addView(pu7Var, vxe.l(0.25f, 0, or7.s4));
                                pu7Var.setMinValue(1);
                                pu7Var.setMaxValue(31);
                                pu7Var.setWrapSelectorWheel(false);
                                pu7Var.setFormatter(new ag((byte) 11));
                                qf qfVar = new qf(pu7Var, pu7Var2, pu7Var3, (byte) 2);
                                pu7Var.setOnValueChangedListener(qfVar);
                                pu7Var2.setMinValue(0);
                                pu7Var2.setMaxValue(11);
                                pu7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                pu7Var2.setFormatter(new ag((byte) 12));
                                pu7Var2.setOnValueChangedListener(qfVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                pu7Var3.setMinValue(i);
                                pu7Var3.setMaxValue(i2);
                                pu7Var3.setWrapSelectorWheel(false);
                                pu7Var3.setFormatter(new ag((byte) 13));
                                linearLayout.addView(pu7Var3, vxe.l(0.25f, 0, or7.s4));
                                pu7Var3.setOnValueChangedListener(qfVar);
                                pu7Var.setValue(31);
                                pu7Var2.setValue(12);
                                pu7Var3.setValue(i2);
                                b(pu7Var, pu7Var2, pu7Var3);
                                wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                wbVar.setGravity(17);
                                cub.X(wbVar, etb.Ji, atbVar);
                                wbVar.setTextSize(1, 14.0f);
                                wbVar.setTypeface(gl.o());
                                wbVar.setText(ue6.M0(2131748811, null));
                                int M = gl.M(8.0f);
                                int i3 = etb.Fi;
                                int v0 = etb.v0(i3, atbVar);
                                int i4 = etb.Hi;
                                int v02 = etb.v0(i4, atbVar);
                                rf0 i0 = etb.i0(M, M, M, M, v0, v02, v02);
                                ytb M2 = cub.M(i3);
                                ytb M3 = cub.M(i4);
                                wbVar.setBackground(i0);
                                cub.j(wbVar, i0, M2, M3, atbVar);
                                zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                wbVar.setOnClickListener(new wf(pu7Var, pu7Var2, pu7Var3, calendar, oi7Var, sedVar, (byte) 2));
                                ((yx0) sedVar.a).N = zhVar;
                                return sedVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, x01 x01Var, TLRPC.WebPage webPage, atb atbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof ov1 ? ((ov1) eVar).y8 : 0L, x01Var, webPage, atbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || rgc.z(user) || dgc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = ue6.M0(2131743251, null);
                                    a0 = ue6.a0("VideoCallAlert", null, 2131743252, rgc.r(user));
                                } else {
                                    M0 = ue6.M0(2131752604, null);
                                    a0 = ue6.a0("CallAlert", null, 2131752605, rgc.r(user));
                                }
                                uh uhVar = new uh(parentActivity);
                                or7.i(uhVar);
                                cub.X(uhVar, etb.j5, null);
                                uhVar.setTextSize(1, 16.0f);
                                uhVar.setGravity((ue6.a0 ? 5 : 3) | 48);
                                uhVar.setText(gl.T2(a0));
                                bc0 bc0Var = new bc0((atb) null);
                                bc0Var.s(gl.M(12.0f));
                                bc0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                bc0Var.q(user);
                                ne0 ne0Var = new ne0(parentActivity);
                                ne0Var.setRoundRadius(gl.M(20.0f));
                                ne0Var.g(user, bc0Var);
                                frameLayout.addView(ne0Var, vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                nf4.x(textView, etb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = ue6.a0;
                                frameLayout.addView(textView, vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(uhVar, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(ue6.M0(2131752607, null), new ah(eVar, user, z, b));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, atb atbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = fg7.s1(i).g3;
                                if ((i2 & 1) != 0) {
                                    m00.s(null, 2131748429, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    m00.s(null, 2131748431, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    m00.s(null, 2131748427, arrayList, 3, arrayList2);
                                }
                                arrayList.add(ue6.M0(2131748430, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
                                alertDialog$Builder.a.S = ue6.M0(2131748428, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    b79 b79Var = new b79(activity, atbVar);
                                    b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                                    b79Var.setTag(Integer.valueOf(i3));
                                    a(b79Var, etb.g7, etb.E5, null);
                                    b79Var.b((CharSequence) arrayList.get(i3), wja.l0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = etb.i6;
                                    rf0 f0 = etb.f0(etb.w0(null, i4, false), 2, -1);
                                    ytb M = cub.M(i4);
                                    b79Var.setBackground(f0);
                                    cub.j(b79Var, f0, null, M, null);
                                    linearLayout.addView(b79Var);
                                    b79Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                }
                                hd o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (ae2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new vh2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(etb.L0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(ue6.M0(2131751481, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (ue6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = gl.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (ue6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = gl.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], vxe.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new ce(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = gl.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = gl.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(ue6.a0("DeleteMessagesOptionAlso", null, 2131751482, rgc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (ae2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, mi7 mi7Var, atb atbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, parentActivity);
                                long e = dgc.h(currentAccount).e();
                                vh2[] vh2VarArr = new vh2[1];
                                sh shVar = new sh(parentActivity);
                                or7.i(shVar);
                                cub.X(shVar, etb.j5, null);
                                shVar.setTextSize(1, 16.0f);
                                shVar.setGravity((ue6.a0 ? 5 : 3) | 48);
                                th thVar = new th(parentActivity, vh2VarArr);
                                alertDialog$Builder.n(thVar);
                                TextView textView = new TextView(parentActivity);
                                nf4.x(textView, etb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                thVar.addView(textView, vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                thVar.addView(shVar, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(ue6.a0("ClearHistory", null, 2131752046, new Object[0]));
                                    if (user != null) {
                                        shVar.setText(gl.T2(ue6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, rgc.r(user))));
                                    } else if (z) {
                                        if (ae2.V(chat)) {
                                            shVar.setText(gl.T2(ue6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            shVar.setText(gl.T2(ue6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        shVar.setText(ue6.M0(2131754097, null));
                                    } else {
                                        shVar.setText(ue6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(ue6.G(i, "DeleteDays", new Object[0]));
                                    shVar.setText(ue6.M0(2131751492, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && ae2.t0(chat)) {
                                    zArr[z2 ? 1 : 0] = true;
                                }
                                if (user != null) {
                                    long j = user.id;
                                    if (j != e) {
                                        if (j != 489000) {
                                        }
                                    }
                                }
                                if (chat != null) {
                                    if (z) {
                                        if (!ae2.t0(chat)) {
                                            if (!ae2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = ue6.M0(2131751555, null);
                                if (chat != null && z && ae2.t0(chat) && !ae2.V(chat)) {
                                    M0 = ue6.M0(2131752048, null);
                                }
                                alertDialog$Builder.j(M0, new o(mi7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                hd hdVar = alertDialog$Builder.a;
                                eVar.showDialog(hdVar);
                                TextView textView2 = (TextView) hdVar.c(-1);
                                if (textView2 != null) {
                                    cub.X(textView2, etb.q7, null);
                                }
                            }

                            public static void q0(int i, atb atbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, eVar.getParentActivity());
                                String M0 = ue6.M0(2131743558, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                if (i == 1) {
                                    hdVar.U = ue6.M0(2131751044, null);
                                } else if (i == 2) {
                                    hdVar.U = ue6.M0(2131751056, null);
                                } else if (i == 3) {
                                    hdVar.U = ue6.M0(2131751050, null);
                                } else if (i == 4) {
                                    hdVar.U = ue6.M0(2131751043, null);
                                } else if (i == 5) {
                                    hdVar.U = ue6.M0(2131751055, null);
                                } else if (i == 6) {
                                    hdVar.U = ue6.M0(2131751049, null);
                                } else if (i == 7) {
                                    hdVar.U = ue6.M0(2131751047, null);
                                } else if (i == 8) {
                                    hdVar.U = ue6.M0(2131751048, null);
                                } else if (i == 9) {
                                    hdVar.U = ue6.M0(2131751039, null);
                                } else if (i == 10) {
                                    hdVar.U = ue6.M0(2131751051, null);
                                } else if (i == 11) {
                                    hdVar.U = ue6.M0(2131751040, null);
                                } else if (i == 12) {
                                    hdVar.U = ue6.M0(2131751052, null);
                                } else if (i == 13) {
                                    hdVar.U = ue6.M0(2131751037, null);
                                } else if (i == 14) {
                                    hdVar.U = ue6.M0(2131751038, null);
                                } else if (i == 15) {
                                    hdVar.U = ue6.M0(2131751045, null);
                                } else if (i == 16) {
                                    hdVar.U = ue6.M0(2131751046, null);
                                } else if (i == 17) {
                                    hdVar.U = ue6.M0(2131751057, null);
                                } else if (i == 18) {
                                    hdVar.U = ue6.M0(2131751058, null);
                                } else if (i == 19) {
                                    hdVar.U = ue6.M0(2131751053, null);
                                } else if (i == 20) {
                                    hdVar.U = ue6.M0(2131751054, null);
                                } else if (i == 21) {
                                    hdVar.U = ue6.M0(2131751041, null);
                                } else if (i == 22) {
                                    hdVar.U = ue6.M0(2131751042, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                eVar.showDialog(hdVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, mi7 mi7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, mi7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static hd r0(e eVar, String str, String str2, atb atbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                hd hdVar = L(eVar.getParentActivity(), str, str2, null, null, atbVar).a;
                                eVar.showDialog(hdVar);
                                return hdVar;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:101:0x069e  */
                            /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:104:0x0609  */
                            /* JADX WARN: Removed duplicated region for block: B:133:0x0486  */
                            /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
                            /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
                            /* JADX WARN: Removed duplicated region for block: B:213:0x038f  */
                            /* JADX WARN: Removed duplicated region for block: B:216:0x03a0  */
                            /* JADX WARN: Removed duplicated region for block: B:220:0x03e2  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
                            /* JADX WARN: Removed duplicated region for block: B:223:0x0394  */
                            /* JADX WARN: Removed duplicated region for block: B:225:0x0345  */
                            /* JADX WARN: Removed duplicated region for block: B:236:0x03ef  */
                            /* JADX WARN: Removed duplicated region for block: B:90:0x03f4  */
                            /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
                            /* JADX WARN: Removed duplicated region for block: B:98:0x0601  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final mi7 mi7Var, final atb atbVar) {
                                long j;
                                boolean z7;
                                bc0 bc0Var;
                                TLRPC.Chat chat2;
                                vh2[] vh2VarArr;
                                oh ohVar;
                                ArrayList arrayList;
                                hd hdVar;
                                bc0 bc0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                bc0 bc0Var3;
                                boolean z9;
                                boolean z10;
                                String str;
                                CharSequence M0;
                                TextView textView;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (chat == null && user == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                final Activity parentActivity = eVar.getParentActivity();
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, parentActivity);
                                long e = dgc.h(currentAccount).e();
                                vh2[] vh2VarArr2 = new vh2[1];
                                oh ohVar2 = new oh(parentActivity);
                                or7.i(ohVar2);
                                cub.X(ohVar2, etb.j5, null);
                                ohVar2.setTextSize(1, 16.0f);
                                ohVar2.setGravity((ue6.a0 ? 5 : 3) | 48);
                                if (!z6 && ae2.T(chat) && ae2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                ph phVar = new ph(parentActivity, vh2VarArr2);
                                hd hdVar2 = alertDialog$Builder.a;
                                hdVar2.H = (byte) 6;
                                alertDialog$Builder.n(phVar);
                                bc0 bc0Var4 = new bc0((atb) null);
                                bc0Var4.s(gl.M(18.0f));
                                ne0 ne0Var = new ne0(parentActivity);
                                ne0Var.setRoundRadius(gl.M(15.0f));
                                phVar.addView(ne0Var, vxe.d(30, 30.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                hn hnVar = new hn(parentActivity, false, false, false);
                                cub.U(hnVar, etb.E8, null);
                                hnVar.setTextSize(gl.M(20.0f));
                                hnVar.setTypeface(gl.o());
                                hnVar.setGravity((ue6.a0 ? 5 : 3) | 16);
                                hnVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        hnVar.setText(ue6.M0(2131752045, null));
                                    } else {
                                        hnVar.setText(ue6.M0(2131752046, null));
                                    }
                                } else if (chat == null) {
                                    hnVar.setText(ue6.M0(2131751510, null));
                                } else if (ae2.Y(chat)) {
                                    hnVar.setText(ue6.M0(2131751891, null));
                                } else if (!ae2.T(chat)) {
                                    hnVar.setText(ue6.M0(2131748734, null));
                                } else if (chat.monoforum) {
                                    hnVar.setText(ue6.M0(2131748738, null));
                                } else if (chat.megagroup) {
                                    hnVar.setText(ue6.M0(2131748734, null));
                                } else {
                                    hnVar.setText(ue6.M0(2131748747, null));
                                }
                                boolean z12 = ue6.a0;
                                phVar.addView(hnVar, vxe.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                phVar.addView(ohVar2, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (ae2.p0(chat)) {
                                    bc0Var = bc0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    bc0Var = bc0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && fg7.s1(currentAccount).V2) && (user != null ? fg7.s1(currentAccount).U2 : fg7.s1(currentAccount).T2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    vh2VarArr = vh2VarArr2;
                                    ohVar = ohVar2;
                                    arrayList = (ArrayList) fg7.s1(currentAccount).S.f(user.id);
                                } else {
                                    vh2VarArr = vh2VarArr2;
                                    ohVar = ohVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((z77) arrayList.get(0)).k == null || (!(((z77) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((z77) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        bc0Var2 = bc0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            vh2 vh2Var = new vh2(1, atbVar, parentActivity);
                                            vh2VarArr[0] = vh2Var;
                                            vh2Var.setBackground(etb.L0(false));
                                            vh2VarArr[0].e(ue6.M0(2131753679, null), "", false, false, false);
                                            hdVar = hdVar2;
                                            vh2VarArr[0].setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), gl.M(10.0f), ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), gl.M(10.0f));
                                            vh2 vh2Var2 = vh2VarArr[0];
                                            zArr[0] = true;
                                            vh2Var2.c(true, false);
                                            vh2VarArr[0].setMultiline(true);
                                            phVar.addView(vh2VarArr[0], vxe.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            vh2VarArr[0].setOnClickListener(new ce(zArr, (byte) 1));
                                            bc0Var3 = bc0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                bc0 bc0Var5 = bc0Var3;
                                                if (rgc.B(user)) {
                                                    bc0Var5.p = 0.6f;
                                                    bc0Var5.f(12);
                                                    ne0Var.n(null, null, bc0Var5, user);
                                                } else if (user.id == j) {
                                                    bc0Var5.p = 0.6f;
                                                    bc0Var5.f(1);
                                                    ne0Var.n(null, null, bc0Var5, user);
                                                } else {
                                                    bc0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    bc0Var5.q(user);
                                                    ne0Var.g(user, bc0Var5);
                                                }
                                            } else {
                                                bc0 bc0Var6 = bc0Var3;
                                                eVar.getCurrentAccount();
                                                bc0Var6.p(chat2 != null ? chat2 : chat);
                                                ne0Var.g(chat2 != null ? chat2 : chat, bc0Var6);
                                            }
                                            if (z2) {
                                                oh ohVar3 = ohVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754072, rgc.r(user))));
                                                        } else if (user.id == j) {
                                                            ohVar3.setText(gl.T2(ue6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754071, rgc.r(user))));
                                                        } else {
                                                            str = null;
                                                            ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754073, rgc.r(user))));
                                                        }
                                                    } else if (ae2.T(chat)) {
                                                        String a0 = chat2 != null ? ue6.a0(null, null, 2131748089, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            ohVar3.setText(gl.T2(ue6.a0(null, null, 2131748386, a0)));
                                                        } else {
                                                            ohVar3.setText(gl.T2(ue6.a0(null, null, 2131752353, a0)));
                                                        }
                                                    } else {
                                                        ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? ue6.a0(null, null, 2131748089, chat2.title) : chat.title;
                                                    if (!ae2.T(chat) || (chat.megagroup && !ae2.t0(chat))) {
                                                        str = null;
                                                        ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        ohVar3.setText(ue6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        ohVar3.setText(ue6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754093, rgc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        ohVar3.setText(gl.T2(ue6.M0(2131754096, null)));
                                                    } else {
                                                        ohVar3.setText(gl.T2(ue6.a0(null, null, 2131754092, rgc.r(user))));
                                                    }
                                                }
                                            } else if (rgc.D(user)) {
                                                str = null;
                                                ohVar.setText(gl.T2(ue6.M0(2131751538, null)));
                                            } else {
                                                oh ohVar4 = ohVar;
                                                str = null;
                                                if (chat == null || !ae2.V(chat)) {
                                                    ohVar4.setText(gl.T2(ue6.M0(2131751542, null)));
                                                    str = null;
                                                } else {
                                                    ohVar4.setText(gl.T2(ue6.M0(2131751541, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = ue6.M0(2131751547, str);
                                            } else if (z) {
                                                M0 = z11 ? ue6.M0(2131752045, str) : ue6.M0(2131752047, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = ue6.M0(ae2.V(chat) ? 2131752388 : 2131751487, str);
                                            } else {
                                                M0 = ae2.T(chat) ? chat.monoforum ? ue6.M0(2131748738, str) : chat.megagroup ? ue6.M0(2131748733, str) : ue6.M0(2131748745, str) : ue6.M0(2131751510, str);
                                            }
                                            hd hdVar3 = hdVar;
                                            alertDialog$Builder.j(M0, new ed() { // from class: lg
                                                @Override // ed
                                                public final void r(hd hdVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final mi7 mi7Var2 = mi7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = rgc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final atb atbVar2 = atbVar;
                                                        if (D) {
                                                            ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, mi7Var2, atbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            vi7 a03 = vi7.a0(eVar2.getCurrentAccount());
                                                            a03.a.c(new vh7(a03, user2.id, new oi7() { // from class: ee
                                                                @Override // oi7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    mi7 mi7Var3 = mi7Var2;
                                                                    if (i2 < 50) {
                                                                        mi7Var3.i(zArr3[0]);
                                                                    } else {
                                                                        ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, mi7Var3, atbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (ae2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final x01 g = alertDialog$Builder.a.g(-1, true, true);
                                                            g.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = fg7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            hc hcVar = new hc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new ohc() { // from class: fe
                                                                @Override // ohc
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    x01.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    mi7 mi7Var3 = mi7Var2;
                                                                    if (user4 == null) {
                                                                        mi7Var3.i(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    se seVar = new se(activity2, chat4, user4, i2, mi7Var3, atbVar2, (byte) 0);
                                                                    te teVar = new te(mi7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = dgc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = ae2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    ne0 ne0Var2 = new ne0(context);
                                                                    bc0 bc0Var7 = new bc0((atb) null);
                                                                    bc0Var7.q(f3);
                                                                    ne0Var2.setRoundRadius(gl.M(30.0f));
                                                                    ne0Var2.g(f3, bc0Var7);
                                                                    frameLayout.addView(ne0Var2, vxe.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    cub.s(imageView, etb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, vxe.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    qh qhVar = new qh(context);
                                                                    bc0 bc0Var8 = new bc0((atb) null);
                                                                    bc0Var8.q(user4);
                                                                    qhVar.setRoundRadius(gl.M(30.0f));
                                                                    qhVar.g(user4, bc0Var8);
                                                                    frameLayout.addView(qhVar, vxe.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ne0 ne0Var3 = new ne0(context);
                                                                    bc0 bc0Var9 = new bc0((atb) null);
                                                                    bc0Var9.p(chat4);
                                                                    ne0Var3.setRoundRadius(gl.M(12.0f));
                                                                    ne0Var3.g(chat4, bc0Var9);
                                                                    frameLayout.addView(ne0Var3, vxe.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    hd hdVar5 = alertDialog$Builder2.a;
                                                                    hdVar5.P0 = -1.0f;
                                                                    hdVar5.W = frameLayout;
                                                                    hdVar5.S = ue6.M0(V ? 2131748743 : 2131748735, null);
                                                                    hdVar5.U = gl.T2(ue6.a0(null, null, V ? 2131748744 : 2131748736, rgc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(ue6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                                    alertDialog$Builder2.h(ue6.M0(2131752562, null), null);
                                                                    alertDialog$Builder2.j(ue6.M0(V ? 2131748747 : 2131748733, null), new m0(teVar, (byte) 12));
                                                                    hdVar5.show();
                                                                    View c = hdVar5.c(-1);
                                                                    if (c instanceof TextView) {
                                                                        cub.X((TextView) c, etb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        mi7Var2 = mi7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    mi7Var2.i(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                            eVar.showDialog(hdVar3);
                                            textView = (TextView) hdVar3.c(-1);
                                            if (textView == null) {
                                                cub.X(textView, etb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        hdVar = hdVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || rgc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                bc0Var3 = bc0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                hd hdVar32 = hdVar;
                                                alertDialog$Builder.j(M0, new ed() { // from class: lg
                                                    @Override // ed
                                                    public final void r(hd hdVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final mi7 mi7Var2 = mi7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = rgc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final atb atbVar2 = atbVar;
                                                            if (D) {
                                                                ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, mi7Var2, atbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                vi7 a03 = vi7.a0(eVar2.getCurrentAccount());
                                                                a03.a.c(new vh7(a03, user2.id, new oi7() { // from class: ee
                                                                    @Override // oi7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        mi7 mi7Var3 = mi7Var2;
                                                                        if (i2 < 50) {
                                                                            mi7Var3.i(zArr3[0]);
                                                                        } else {
                                                                            ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, mi7Var3, atbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (ae2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final x01 g = alertDialog$Builder.a.g(-1, true, true);
                                                                g.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = fg7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                hc hcVar = new hc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new ohc() { // from class: fe
                                                                    @Override // ohc
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        x01.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        mi7 mi7Var3 = mi7Var2;
                                                                        if (user4 == null) {
                                                                            mi7Var3.i(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        se seVar = new se(activity2, chat4, user4, i2, mi7Var3, atbVar2, (byte) 0);
                                                                        te teVar = new te(mi7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = dgc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = ae2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        ne0 ne0Var2 = new ne0(context);
                                                                        bc0 bc0Var7 = new bc0((atb) null);
                                                                        bc0Var7.q(f3);
                                                                        ne0Var2.setRoundRadius(gl.M(30.0f));
                                                                        ne0Var2.g(f3, bc0Var7);
                                                                        frameLayout.addView(ne0Var2, vxe.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        cub.s(imageView, etb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, vxe.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        qh qhVar = new qh(context);
                                                                        bc0 bc0Var8 = new bc0((atb) null);
                                                                        bc0Var8.q(user4);
                                                                        qhVar.setRoundRadius(gl.M(30.0f));
                                                                        qhVar.g(user4, bc0Var8);
                                                                        frameLayout.addView(qhVar, vxe.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ne0 ne0Var3 = new ne0(context);
                                                                        bc0 bc0Var9 = new bc0((atb) null);
                                                                        bc0Var9.p(chat4);
                                                                        ne0Var3.setRoundRadius(gl.M(12.0f));
                                                                        ne0Var3.g(chat4, bc0Var9);
                                                                        frameLayout.addView(ne0Var3, vxe.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        hd hdVar5 = alertDialog$Builder2.a;
                                                                        hdVar5.P0 = -1.0f;
                                                                        hdVar5.W = frameLayout;
                                                                        hdVar5.S = ue6.M0(V ? 2131748743 : 2131748735, null);
                                                                        hdVar5.U = gl.T2(ue6.a0(null, null, V ? 2131748744 : 2131748736, rgc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(ue6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                                        alertDialog$Builder2.h(ue6.M0(2131752562, null), null);
                                                                        alertDialog$Builder2.j(ue6.M0(V ? 2131748747 : 2131748733, null), new m0(teVar, (byte) 12));
                                                                        hdVar5.show();
                                                                        View c = hdVar5.c(-1);
                                                                        if (c instanceof TextView) {
                                                                            cub.X((TextView) c, etb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            mi7Var2 = mi7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        mi7Var2.i(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                                eVar.showDialog(hdVar32);
                                                textView = (TextView) hdVar32.c(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        vh2 vh2Var3 = new vh2(1, atbVar, parentActivity);
                                        vh2VarArr[0] = vh2Var3;
                                        vh2Var3.setBackground(etb.L0(false));
                                        if (!z8) {
                                            if (!ae2.T(chat) || chat.megagroup) {
                                                vh2VarArr[0].e(ue6.M0(2131751493, null), "", false, false, false);
                                            } else {
                                                vh2VarArr[0].e(ue6.M0(2131751514, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            vh2VarArr[0].e(ue6.a0(null, null, 2131752037, rgc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            vh2VarArr[0].e(ue6.a0(null, null, 2131751482, rgc.k(user, true)), "", false, false, false);
                                        }
                                        vh2VarArr[0].setMultiline(z10);
                                        bc0Var3 = bc0Var2;
                                        vh2VarArr[0].setPadding(!ue6.a0 ? gl.M(16.0f) : gl.M(f2), gl.M(f), !ue6.a0 ? gl.M(f2) : gl.M(16.0f), gl.M(f));
                                        phVar.addView(vh2VarArr[0], vxe.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        kg kgVar = new kg(z8, chat, alertDialog$Builder, zArr);
                                        vh2VarArr[0].setOnClickListener(new t(zArr, kgVar, (byte) 15));
                                        if (z5) {
                                            vh2 vh2Var4 = vh2VarArr[0];
                                            zArr[0] = true;
                                            vh2Var4.c(true, false);
                                            kgVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        hd hdVar322 = hdVar;
                                        alertDialog$Builder.j(M0, new ed() { // from class: lg
                                            @Override // ed
                                            public final void r(hd hdVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final mi7 mi7Var2 = mi7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = rgc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final atb atbVar2 = atbVar;
                                                    if (D) {
                                                        ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, mi7Var2, atbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        vi7 a03 = vi7.a0(eVar2.getCurrentAccount());
                                                        a03.a.c(new vh7(a03, user2.id, new oi7() { // from class: ee
                                                            @Override // oi7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                mi7 mi7Var3 = mi7Var2;
                                                                if (i2 < 50) {
                                                                    mi7Var3.i(zArr3[0]);
                                                                } else {
                                                                    ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, mi7Var3, atbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (ae2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final x01 g = alertDialog$Builder.a.g(-1, true, true);
                                                        g.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = fg7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        hc hcVar = new hc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new ohc() { // from class: fe
                                                            @Override // ohc
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                x01.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                mi7 mi7Var3 = mi7Var2;
                                                                if (user4 == null) {
                                                                    mi7Var3.i(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                se seVar = new se(activity2, chat4, user4, i2, mi7Var3, atbVar2, (byte) 0);
                                                                te teVar = new te(mi7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = dgc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = ae2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                ne0 ne0Var2 = new ne0(context);
                                                                bc0 bc0Var7 = new bc0((atb) null);
                                                                bc0Var7.q(f3);
                                                                ne0Var2.setRoundRadius(gl.M(30.0f));
                                                                ne0Var2.g(f3, bc0Var7);
                                                                frameLayout.addView(ne0Var2, vxe.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                cub.s(imageView, etb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, vxe.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                qh qhVar = new qh(context);
                                                                bc0 bc0Var8 = new bc0((atb) null);
                                                                bc0Var8.q(user4);
                                                                qhVar.setRoundRadius(gl.M(30.0f));
                                                                qhVar.g(user4, bc0Var8);
                                                                frameLayout.addView(qhVar, vxe.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                ne0 ne0Var3 = new ne0(context);
                                                                bc0 bc0Var9 = new bc0((atb) null);
                                                                bc0Var9.p(chat4);
                                                                ne0Var3.setRoundRadius(gl.M(12.0f));
                                                                ne0Var3.g(chat4, bc0Var9);
                                                                frameLayout.addView(ne0Var3, vxe.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                hd hdVar5 = alertDialog$Builder2.a;
                                                                hdVar5.P0 = -1.0f;
                                                                hdVar5.W = frameLayout;
                                                                hdVar5.S = ue6.M0(V ? 2131748743 : 2131748735, null);
                                                                hdVar5.U = gl.T2(ue6.a0(null, null, V ? 2131748744 : 2131748736, rgc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(ue6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                                alertDialog$Builder2.h(ue6.M0(2131752562, null), null);
                                                                alertDialog$Builder2.j(ue6.M0(V ? 2131748747 : 2131748733, null), new m0(teVar, (byte) 12));
                                                                hdVar5.show();
                                                                View c = hdVar5.c(-1);
                                                                if (c instanceof TextView) {
                                                                    cub.X((TextView) c, etb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    mi7Var2 = mi7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                mi7Var2.i(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                        eVar.showDialog(hdVar322);
                                        textView = (TextView) hdVar322.c(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        hdVar = hdVar2;
                                        bc0Var2 = bc0Var;
                                    }
                                } else {
                                    hdVar = hdVar2;
                                    bc0Var2 = bc0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                vh2 vh2Var32 = new vh2(1, atbVar, parentActivity);
                                vh2VarArr[0] = vh2Var32;
                                vh2Var32.setBackground(etb.L0(false));
                                if (!z8) {
                                }
                                vh2VarArr[0].setMultiline(z10);
                                bc0Var3 = bc0Var2;
                                vh2VarArr[0].setPadding(!ue6.a0 ? gl.M(16.0f) : gl.M(f2), gl.M(f), !ue6.a0 ? gl.M(f2) : gl.M(16.0f), gl.M(f));
                                phVar.addView(vh2VarArr[0], vxe.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                kg kgVar2 = new kg(z8, chat, alertDialog$Builder, zArr);
                                vh2VarArr[0].setOnClickListener(new t(zArr, kgVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                hd hdVar3222 = hdVar;
                                alertDialog$Builder.j(M0, new ed() { // from class: lg
                                    @Override // ed
                                    public final void r(hd hdVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final mi7 mi7Var2 = mi7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = rgc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final atb atbVar2 = atbVar;
                                            if (D) {
                                                ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, mi7Var2, atbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                vi7 a03 = vi7.a0(eVar2.getCurrentAccount());
                                                a03.a.c(new vh7(a03, user2.id, new oi7() { // from class: ee
                                                    @Override // oi7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        mi7 mi7Var3 = mi7Var2;
                                                        if (i2 < 50) {
                                                            mi7Var3.i(zArr3[0]);
                                                        } else {
                                                            ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, mi7Var3, atbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (ae2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final x01 g = alertDialog$Builder.a.g(-1, true, true);
                                                g.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = fg7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                hc hcVar = new hc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new ohc() { // from class: fe
                                                    @Override // ohc
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        x01.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        mi7 mi7Var3 = mi7Var2;
                                                        if (user4 == null) {
                                                            mi7Var3.i(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        se seVar = new se(activity2, chat4, user4, i2, mi7Var3, atbVar2, (byte) 0);
                                                        te teVar = new te(mi7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = dgc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = ae2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        ne0 ne0Var2 = new ne0(context);
                                                        bc0 bc0Var7 = new bc0((atb) null);
                                                        bc0Var7.q(f3);
                                                        ne0Var2.setRoundRadius(gl.M(30.0f));
                                                        ne0Var2.g(f3, bc0Var7);
                                                        frameLayout.addView(ne0Var2, vxe.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        cub.s(imageView, etb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, vxe.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        qh qhVar = new qh(context);
                                                        bc0 bc0Var8 = new bc0((atb) null);
                                                        bc0Var8.q(user4);
                                                        qhVar.setRoundRadius(gl.M(30.0f));
                                                        qhVar.g(user4, bc0Var8);
                                                        frameLayout.addView(qhVar, vxe.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        ne0 ne0Var3 = new ne0(context);
                                                        bc0 bc0Var9 = new bc0((atb) null);
                                                        bc0Var9.p(chat4);
                                                        ne0Var3.setRoundRadius(gl.M(12.0f));
                                                        ne0Var3.g(chat4, bc0Var9);
                                                        frameLayout.addView(ne0Var3, vxe.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        hd hdVar5 = alertDialog$Builder2.a;
                                                        hdVar5.P0 = -1.0f;
                                                        hdVar5.W = frameLayout;
                                                        hdVar5.S = ue6.M0(V ? 2131748743 : 2131748735, null);
                                                        hdVar5.U = gl.T2(ue6.a0(null, null, V ? 2131748744 : 2131748736, rgc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(ue6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                        alertDialog$Builder2.h(ue6.M0(2131752562, null), null);
                                                        alertDialog$Builder2.j(ue6.M0(V ? 2131748747 : 2131748733, null), new m0(teVar, (byte) 12));
                                                        hdVar5.show();
                                                        View c = hdVar5.c(-1);
                                                        if (c instanceof TextView) {
                                                            cub.X((TextView) c, etb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            mi7Var2 = mi7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        mi7Var2.i(z17);
                                    }
                                });
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                eVar.showDialog(hdVar3222);
                                textView = (TextView) hdVar3222.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static hd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                hd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.c(-1)) != null) {
                                    cub.X(textView, etb.q7, null);
                                }
                                return M;
                            }

                            public static hd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, atb atbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
                                final String p = pt7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? rw6.g("color_", p, sharedPreferences, -16776961) : bh3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout l = nf4.l(activity, 1);
                                String[] strArr = {ue6.M0(2131751969, null), ue6.M0(2131751974, null), ue6.M0(2131751963, null), ue6.M0(2131751975, null), ue6.M0(2131751976, null), ue6.M0(2131751977, null), ue6.M0(2131751965, null), ue6.M0(2131751970, null), ue6.M0(2131751964, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    b79 b79Var = new b79(activity, atbVar);
                                    b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                                    b79Var.setTag(Integer.valueOf(i3));
                                    int i4 = dqb.e[i3];
                                    b79Var.a(i4, i4);
                                    b79Var.b(strArr[i3], i2 == dqb.f[i3]);
                                    l.addView(b79Var);
                                    b79Var.setOnClickListener(new mf(l, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
                                String M0 = ue6.M0(2131748732, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                alertDialog$Builder.n(l);
                                alertDialog$Builder.j(ue6.M0(2131745265, null), new ed() { // from class: nf
                                    @Override // ed
                                    public final void r(hd hdVar2, int i5) {
                                        SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(m00.i("color_", p), iArr2[0]);
                                            pt7.n(dgc.t0).f(j3, j2);
                                        } else {
                                            int i6 = i;
                                            if (i6 == 1) {
                                                edit.putInt("MessagesLed", iArr2[0]);
                                            } else if (i6 == 0) {
                                                edit.putInt("GroupLed", iArr2[0]);
                                            } else if (i6 == 3) {
                                                edit.putInt("StoriesLed", iArr2[0]);
                                            } else if (i6 == 5 || i6 == 4) {
                                                edit.putInt("ReactionLed", iArr2[0]);
                                            } else {
                                                edit.putInt("ChannelLed", iArr2[0]);
                                            }
                                            pt7.n(dgc.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(ue6.M0(2131748731, null), new kf(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(ue6.M0(2131751557, null), new o(p, runnable, (byte) 5));
                                }
                                return hdVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = ue6.M0(2131751745, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.a0("ContactNotRegistered", null, 2131751746, pw2.m(0, str, str2));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131748920, null), new ye((byte) 0, str3, eVar));
                                eVar.showDialog(hdVar);
                            }

                            public static hd u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = ue6.M0(R.string.AppName, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = str;
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                if (z) {
                                    alertDialog$Builder.g(ue6.M0(2131743463, null), new pg(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final oi7 oi7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = etb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, etb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = gl.T2(ue6.M0(2131751731, null));
                                alertDialog$Builder.j(ue6.M0(2131751730, null), new ed() { // from class: ug
                                    @Override // ed
                                    public final void r(hd hdVar, int i2) {
                                        byte b2 = b;
                                        oi7 oi7Var2 = oi7Var;
                                        switch (b2) {
                                            case 0:
                                                oi7Var2.a(1);
                                                break;
                                            default:
                                                oi7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(ue6.M0(2131751729, null), new ed() { // from class: ug
                                    @Override // ed
                                    public final void r(hd hdVar, int i2) {
                                        byte b22 = b2;
                                        oi7 oi7Var2 = oi7Var;
                                        switch (b22) {
                                            case 0:
                                                oi7Var2.a(1);
                                                break;
                                            default:
                                                oi7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, pu7Var2.getValue());
                                calendar.set(1, pu7Var3.getValue());
                                pu7Var.setMinValue(1);
                                pu7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, af afVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final pu7 pu7Var = new pu7(context, null);
                                final pu7 pu7Var2 = new pu7(context, null);
                                final pu7 pu7Var3 = new pu7(context, null);
                                linearLayout.addView(pu7Var2, vxe.l(0.3f, 0, -2));
                                final byte b = 0;
                                pu7Var2.setOnScrollListener(new mu7() { // from class: pf
                                    @Override // mu7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        pu7 pu7Var4 = pu7Var3;
                                        pu7 pu7Var5 = pu7Var;
                                        pu7 pu7Var6 = pu7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                pu7Var.setMinValue(0);
                                pu7Var.setMaxValue(11);
                                linearLayout.addView(pu7Var, vxe.l(0.3f, 0, -2));
                                pu7Var.setFormatter(new e((byte) 22));
                                pu7Var.setOnValueChangedListener(new qf(pu7Var2, pu7Var, pu7Var3, (byte) 0));
                                final byte b2 = 1;
                                pu7Var.setOnScrollListener(new mu7() { // from class: pf
                                    @Override // mu7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        pu7 pu7Var4 = pu7Var3;
                                        pu7 pu7Var5 = pu7Var;
                                        pu7 pu7Var6 = pu7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                pu7Var3.setMinValue(i + i7);
                                pu7Var3.setMaxValue(i2 + i7);
                                pu7Var3.setValue(i7 + i3);
                                linearLayout.addView(pu7Var3, vxe.l(0.4f, 0, -2));
                                pu7Var3.setOnValueChangedListener(new qf(pu7Var2, pu7Var, pu7Var3, (byte) 1));
                                final byte b3 = 2;
                                pu7Var3.setOnScrollListener(new mu7() { // from class: pf
                                    @Override // mu7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        pu7 pu7Var4 = pu7Var3;
                                        pu7 pu7Var5 = pu7Var;
                                        pu7 pu7Var6 = pu7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    ij.d(pu7Var6, pu7Var5, pu7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(pu7Var2, pu7Var, pu7Var3);
                                if (z) {
                                    d(pu7Var2, pu7Var, pu7Var3);
                                }
                                if (i4 != -1) {
                                    pu7Var2.setValue(i4);
                                    pu7Var.setValue(i5);
                                    pu7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(ue6.M0(2131745265, null), new rf(z, pu7Var2, pu7Var, pu7Var3, afVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, gj gjVar) {
                                if (context == null) {
                                    return;
                                }
                                int w0 = etb.w0(null, etb.j5, false);
                                int w02 = etb.w0(null, etb.h5, false);
                                etb.w0(null, etb.Aj, false);
                                etb.w0(null, etb.Ej, false);
                                etb.w0(null, etb.E8, false);
                                etb.w0(null, etb.G8, false);
                                etb.w0(null, etb.i6, false);
                                int w03 = etb.w0(null, etb.Ji, false);
                                int w04 = etb.w0(null, etb.Fi, false);
                                int w05 = etb.w0(null, etb.Hi, false);
                                sed sedVar = new sed(context, null);
                                ((yx0) sedVar.a).u0 = false;
                                pu7 pu7Var = new pu7(context, null);
                                pu7Var.setTextColor(w0);
                                pu7Var.setTextOffset(gl.M(10.0f));
                                pu7Var.setItemCount(5);
                                ei eiVar = new ei(context, null);
                                eiVar.setItemCount(5);
                                eiVar.setTextColor(w0);
                                eiVar.setTextOffset(-gl.M(10.0f));
                                gi giVar = new gi(context, null);
                                giVar.setItemCount(5);
                                giVar.setTextColor(w0);
                                giVar.setTextOffset(-gl.M(34.0f));
                                pu7 pu7Var2 = pu7Var;
                                zh zhVar = new zh(context, pu7Var2, eiVar, giVar, (byte) 2);
                                zhVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                zhVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(w0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(gl.o());
                                frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                wb wbVar = new wb(context, (byte) 2);
                                linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                pu7Var2.setMinValue(0);
                                pu7Var2.setMaxValue(365);
                                pu7Var2.setWrapSelectorWheel(false);
                                pu7Var2.setFormatter(new e((byte) 25));
                                he heVar = new he((Object) pu7Var2, (Object) eiVar, (Object) giVar, (byte) 1);
                                pu7Var2.setOnValueChangedListener(heVar);
                                eiVar.setMinValue(0);
                                eiVar.setMaxValue(23);
                                linearLayout.addView(eiVar, vxe.l(0.2f, 0, or7.s4));
                                eiVar.setFormatter(new e((byte) 26));
                                eiVar.setOnValueChangedListener(heVar);
                                giVar.setMinValue(0);
                                giVar.setMaxValue(59);
                                giVar.setValue(0);
                                giVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(giVar, vxe.l(0.3f, 0, or7.s4));
                                giVar.setOnValueChangedListener(heVar);
                                if (j > 0 && j != 2147483646) {
                                    long j2 = j * 1000;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.set(12, 0);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    calendar.set(11, 0);
                                    int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                    calendar.setTimeInMillis(j2);
                                    if (timeInMillis >= 0) {
                                        giVar.setValue(calendar.get(12));
                                        eiVar.setValue(calendar.get(11));
                                        pu7Var2 = pu7Var2;
                                        pu7Var2.setValue(timeInMillis);
                                    } else {
                                        pu7Var2 = pu7Var2;
                                    }
                                }
                                g(null, null, 0L, 0L, 0, pu7Var2, eiVar, giVar);
                                wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                wbVar.setGravity(17);
                                wbVar.setTextColor(w03);
                                wbVar.setTextSize(1, 14.0f);
                                wbVar.setTypeface(gl.o());
                                int M = gl.M(8.0f);
                                wbVar.setBackgroundDrawable(etb.i0(M, M, M, M, w04, w05, w05));
                                wbVar.setText(str2);
                                zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                wbVar.setOnClickListener(new wf(pu7Var2, eiVar, giVar, calendar, gjVar, sedVar, (byte) 0));
                                yx0 yx0Var = (yx0) sedVar.a;
                                yx0Var.N = zhVar;
                                yx0Var.show();
                                yx0Var.o0(w02);
                                yx0Var.H(w02);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                            
                                if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:154:0x06b0  */
                            /* JADX WARN: Removed duplicated region for block: B:157:0x06fc  */
                            /* JADX WARN: Removed duplicated region for block: B:160:0x07d4  */
                            /* JADX WARN: Removed duplicated region for block: B:171:0x0879  */
                            /* JADX WARN: Removed duplicated region for block: B:175:0x0945  */
                            /* JADX WARN: Removed duplicated region for block: B:178:0x0953  */
                            /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
                            /* JADX WARN: Removed duplicated region for block: B:194:0x0814  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x0714  */
                            /* JADX WARN: Removed duplicated region for block: B:258:0x06d7  */
                            /* JADX WARN: Type inference failed for: r8v31 */
                            /* JADX WARN: Type inference failed for: r8v32, types: [atb, ed, java.lang.String] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final z77 z77Var, final SparseArray[] sparseArrayArr, final u77 u77Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final vm1 vm1Var, final atb atbVar) {
                                Activity parentActivity;
                                boolean z;
                                long j2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                int i3;
                                int i4;
                                boolean z5;
                                boolean z6;
                                boolean z7;
                                boolean z8;
                                int i5;
                                hd hdVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                vh2 vh2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                hd hdVar2;
                                String str2;
                                boolean z13;
                                String str3;
                                ?? r8;
                                AlertDialog$Builder alertDialog$Builder;
                                TextView textView;
                                TextView textView2;
                                int i9;
                                int i10;
                                boolean z14;
                                TLRPC.MessageAction messageAction2;
                                int i11;
                                int i12;
                                final int i13;
                                TLRPC.Message message;
                                int i14;
                                z77 z77Var2 = z77Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, atbVar, parentActivity);
                                float f = vm1Var != null ? 0.5f : 0.6f;
                                hd hdVar3 = alertDialog$Builder2.a;
                                hdVar3.R0 = f;
                                int size = u77Var != null ? u77Var.d.size() : z77Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = bh3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (z77Var2 == null || (message = z77Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (u77Var != null) {
                                            ArrayList arrayList = u77Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((z77) arrayList.get(0)).k != null && ((z77) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((z77) arrayList.get(0)).k.date;
                                                i13 = ((z77) arrayList.get(0)).k.schedule_repeat_period;
                                                i12 = i15;
                                            }
                                        }
                                        i12 = 0;
                                        i13 = 0;
                                    } else {
                                        i12 = message.date;
                                        i13 = i14;
                                    }
                                    if (i12 > 0 && i13 > 0) {
                                        String a0 = ue6.a0(null, null, 2131748260, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = ue6.M0(2131748256, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = ue6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = ue6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = ue6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, atbVar, parentActivity);
                                        String M0 = ue6.M0(2131748254, null);
                                        hd hdVar4 = alertDialog$Builder3.a;
                                        hdVar4.S = M0;
                                        hdVar4.U = ue6.M0(2131748255, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new ed() { // from class: yg
                                            @Override // ed
                                            public final void r(hd hdVar5, int i17) {
                                                u77 u77Var2 = u77.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (u77Var2 != null) {
                                                    ArrayList arrayList2 = u77Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        oca.B(i18).t((z77) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                oca.B(i18).t(z77Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(ue6.M0(2131748267, null), new ed() { // from class: ch
                                            @Override // ed
                                            public final void r(hd hdVar5, int i17) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList2;
                                                int i18;
                                                long j4;
                                                ArrayList arrayList3;
                                                TLRPC.Peer peer;
                                                int i19;
                                                long j5;
                                                ArrayList arrayList4;
                                                boolean z18 = z17;
                                                int i20 = currentAccount;
                                                long e = z18 ? dgc.h(i20).e() : j3;
                                                z77 z77Var3 = z77Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (z77Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    u77 u77Var2 = u77Var;
                                                    if (u77Var2 != null) {
                                                        ArrayList arrayList7 = u77Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            z77 z77Var4 = (z77) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(z77Var4.e1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (z77Var4.k.random_id == 0 || z77Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(z77Var4.k.random_id));
                                                                    arrayList5 = arrayList8;
                                                                }
                                                            } else {
                                                                i19 = i20;
                                                                j5 = e;
                                                                arrayList4 = arrayList6;
                                                            }
                                                            i23++;
                                                            arrayList6 = arrayList4;
                                                            i20 = i19;
                                                            e = j5;
                                                        }
                                                        i18 = i20;
                                                        j4 = e;
                                                    } else {
                                                        i18 = i20;
                                                        j4 = e;
                                                        arrayList6.add(Integer.valueOf(z77Var3.e1()));
                                                        if (encryptedChat2 != null && z77Var3.k.random_id != 0 && z77Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(z77Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            fg7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = z77Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    fg7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = z77Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                } else {
                                                    long j7 = e;
                                                    int i24 = 1;
                                                    while (i24 >= 0) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        int i25 = 0;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i25 >= sparseArrayArr2[i24].size()) {
                                                                break;
                                                            }
                                                            arrayList10.add(Integer.valueOf(sparseArrayArr2[i24].keyAt(i25)));
                                                            i25++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            ArrayList arrayList11 = new ArrayList();
                                                            for (int i26 = 0; i26 < sparseArrayArr2[i24].size(); i26++) {
                                                                z77 z77Var5 = (z77) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = z77Var5.k.random_id;
                                                                if (j8 != 0 && z77Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        fg7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(ue6.M0(2131752562, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        hdVar4.O = new DialogInterface.OnDismissListener() { // from class: zg
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                vm1 vm1Var2 = vm1Var;
                                                switch (b2) {
                                                    case 0:
                                                        vm1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (vm1Var2 != null) {
                                                            vm1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (vm1Var2 != null) {
                                                            vm1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    z77Var2 = z77Var;
                                }
                                final vm1 vm1Var2 = vm1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                fg7.s1(i17).l4.h.g(TimeUnit.SECONDS);
                                if (z77Var2 != null) {
                                    z3 = !z77Var2.T2() || Math.abs(currentTime - z77Var2.k.date) > 86400;
                                    if (z77Var2.P3()) {
                                        TLRPC.Message message2 = z77Var2.k;
                                        z4 = message2.paid_suggested_post_stars;
                                        z2 = message2.paid_suggested_post_ton;
                                    } else {
                                        z4 = false;
                                        z2 = false;
                                    }
                                } else {
                                    int i18 = 0;
                                    z2 = false;
                                    boolean z18 = false;
                                    boolean z19 = false;
                                    while (i18 < 2) {
                                        int i19 = 0;
                                        while (true) {
                                            i3 = i18;
                                            if (i19 < sparseArrayArr[i18].size()) {
                                                z77 z77Var3 = (z77) sparseArrayArr[i3].valueAt(i19);
                                                if (z77Var3.T2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (z77Var3.P3()) {
                                                    TLRPC.Message message3 = z77Var3.k;
                                                    z19 |= message3.paid_suggested_post_stars;
                                                    z2 |= message3.paid_suggested_post_ton;
                                                }
                                                i19 = i4 + 1;
                                                i18 = i3;
                                            }
                                        }
                                        i18 = i3 + 1;
                                    }
                                    z3 = z18;
                                    z4 = z19;
                                }
                                if (u77Var != null) {
                                    ArrayList arrayList2 = u77Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        z77 z77Var4 = (z77) arrayList2.get(i20);
                                        if (z77Var4.P3()) {
                                            TLRPC.Message message4 = z77Var4.k;
                                            i11 = i20;
                                            z6 |= message4.paid_suggested_post_stars;
                                            z2 |= message4.paid_suggested_post_ton;
                                        } else {
                                            i11 = i20;
                                        }
                                        i20 = i11 + 1;
                                    }
                                } else {
                                    z5 = z3;
                                    z6 = z4;
                                }
                                final boolean[] zArr = new boolean[1];
                                boolean z20 = user != null && fg7.s1(i17).V2;
                                int i21 = user != null ? fg7.s1(i17).U2 : fg7.s1(i17).T2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || ae2.T(chat) || encryptedChat != null) {
                                                hdVar = hdVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == dgc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (z77Var2 != null) {
                                                    i6 = (z77Var2.m4() || !((messageAction = z77Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(z77Var2.N3() || z7 || ae2.N(chat)) || currentTime - z77Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !z77Var2.N3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                z77 z77Var5 = (z77) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = z77Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((z77Var5.N3() || z7 || (chat != null && ae2.w(2, chat))) && currentTime - z77Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !z77Var5.N3()) {
                                                                        z11 = true;
                                                                        i24 = i25 + 1;
                                                                        i22 = i8;
                                                                    }
                                                                }
                                                                z11 = z21;
                                                                i24 = i25 + 1;
                                                                i22 = i8;
                                                            }
                                                        }
                                                        i22 = i8 - 1;
                                                    }
                                                    i6 = i23;
                                                }
                                                if (i6 <= 0 || !z5 || (user != null && rgc.z(user))) {
                                                    hdVar = hdVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    vh2 vh2Var2 = new vh2(1, atbVar, parentActivity);
                                                    vh2Var2.setBackgroundDrawable(etb.L0(false));
                                                    if (z8) {
                                                        vh2Var = vh2Var2;
                                                        vh2Var.e(ue6.a0("DeleteMessagesOptionAlso", null, 2131751482, rgc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        vh2Var = vh2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751483;
                                                        } else if (z11 || i6 == size) {
                                                            vh2Var.e(ue6.M0(2131751497, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751483;
                                                            str = null;
                                                        }
                                                        vh2Var.e(ue6.M0(i7, str), "", false, false, false);
                                                    }
                                                    vh2 vh2Var3 = vh2Var;
                                                    vh2Var3.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                                    frameLayout.addView(vh2Var3, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    vh2Var3.setOnClickListener(new ce(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    hdVar3.H = (byte) 9;
                                                    hdVar = hdVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (z77Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = z77Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (u77Var != null) {
                                                        arrayList3.addAll(u77Var.d);
                                                    } else {
                                                        arrayList3.add(z77Var2);
                                                    }
                                                }
                                                i9 = (!z77Var2.m4() && z77.B0(z77Var2.k) == j && ((messageAction2 = z77Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && z77Var2.N3() && currentTime - z77Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        z77 z77Var6 = (z77) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && z77Var6.N3()) {
                                                            TLRPC.Message message5 = z77Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(z77Var6);
                                                        i29 = i30 + 1;
                                                        i26 = i10;
                                                    }
                                                    i26--;
                                                    i27 = i28;
                                                }
                                                i9 = i27;
                                            }
                                            int i31 = i9;
                                            byte b2 = 0;
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new dh(b2)).mapToLong(new eh(b2)).distinct().mapToObj(new LongFunction() { // from class: fh
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? fg7.s1(i32).X1(Long.valueOf(j4)) : fg7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new dh((byte) 1)).filter(new gh((byte) 0, dgc.h(i17).e())).collect(Collectors.toCollection(new nm1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    sf3 sf3Var = new sf3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (vm1Var2 != null) {
                                                        final byte b3 = 0;
                                                        sf3Var.G0 = new DialogInterface.OnDismissListener() { // from class: zg
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                vm1 vm1Var22 = vm1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        vm1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (vm1Var22 != null) {
                                                                            vm1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (vm1Var22 != null) {
                                                                            vm1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    sf3Var.show();
                                                    return;
                                                }
                                                final hd[] hdVarArr = {new hd(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = fg7.i1(chat);
                                                    tL_channels_getParticipant.participant = fg7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final vm1 vm1Var3 = vm1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: hh
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final hd[] hdVarArr2 = hdVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final z77 z77Var7 = z77Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final u77 u77Var2 = u77Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final vm1 vm1Var4 = vm1Var3;
                                                            final atb atbVar2 = atbVar;
                                                            gl.d3(new Runnable() { // from class: oe
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    hd[] hdVarArr3 = hdVarArr2;
                                                                    int[] iArr7 = iArr5;
                                                                    iArr7[0] = iArr7[0] + 1;
                                                                    int[] iArr8 = iArr6;
                                                                    int i37 = i33;
                                                                    iArr8[i37] = 0;
                                                                    TLObject tLObject2 = tLObject;
                                                                    TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                    if (tLObject2 != null) {
                                                                        channelParticipantArr4[i37] = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                                    }
                                                                    if (iArr7[0] == i34) {
                                                                        try {
                                                                            hdVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        hdVarArr3[0] = null;
                                                                        ij.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, z77Var7, sparseArrayArr2, u77Var2, i35, i36, channelParticipantArr4, runnable2, vm1Var4, atbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    vm1Var2 = vm1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                gl.e3(new va7((Object) hdVarArr, (Object) iArr, i17, (Object) vm1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                vh2 vh2Var4 = new vh2(1, atbVar, parentActivity);
                                                vh2Var4.setBackgroundDrawable(etb.L0(false));
                                                vh2Var4.e(ue6.M0(2131751483, null), "", false, false, false);
                                                vh2Var4.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                                frameLayout2.addView(vh2Var4, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                vh2Var4.setOnClickListener(new ce(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                hdVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            hdVar = hdVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        hd hdVar5 = hdVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        ed edVar = new ed() { // from class: bh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // ed
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void r(hd hdVar6, int i37) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList6;
                                                int i38;
                                                long j5;
                                                char c;
                                                ArrayList arrayList7;
                                                ?? r3;
                                                ArrayList arrayList8;
                                                long j6;
                                                int i39;
                                                int size3;
                                                int i40;
                                                long j7;
                                                TLRPC.Peer peer;
                                                long j8;
                                                boolean z23 = z12;
                                                int i41 = i36;
                                                long e = z23 ? dgc.h(i41).e() : j4;
                                                z77 z77Var7 = z77Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (z77Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    u77 u77Var2 = u77Var;
                                                    if (u77Var2 != null) {
                                                        ArrayList arrayList12 = u77Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            z77 z77Var8 = (z77) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (z77.c3(z77Var8.k)) {
                                                                arrayList10.add(z77Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(z77Var8.e1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (z77Var8.k.random_id != 0 && z77Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(z77Var8.k.random_id));
                                                                        arrayList9 = arrayList13;
                                                                    }
                                                                    i44++;
                                                                    e = j8;
                                                                    i41 = i45;
                                                                }
                                                            }
                                                            j8 = e;
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                        i38 = i41;
                                                        j5 = e;
                                                    } else {
                                                        i38 = i41;
                                                        j5 = e;
                                                        c = 0;
                                                        if (z77.c3(z77Var7.k)) {
                                                            arrayList10.add(z77Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(z77Var7.e1()));
                                                            if (encryptedChat2 != null && z77Var7.k.random_id != 0 && z77Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(z77Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = z77Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    fg7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
                                                                } else {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                }
                                                                size3 = arrayList8.size();
                                                                i40 = r3;
                                                                while (i40 < size3) {
                                                                    Object obj = arrayList8.get(i40);
                                                                    i40++;
                                                                    z77 z77Var9 = (z77) obj;
                                                                    fg7 s1 = fg7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(z77Var9.e1()));
                                                                    if (j6 == 0 || !bh3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = ae2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    vi7 messagesStorage = s1.getMessagesStorage();
                                                                    int P0 = z77Var9.P0();
                                                                    messagesStorage.getClass();
                                                                    fl6 fl6Var = new fl6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(P0));
                                                                    fl6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new kd7((Object) messagesStorage, (Object) fl6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().P0(j6, arrayList15, true, true, z77.c5(z77Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().T1(j6, j7, arrayList15, null);
                                                                    or7 notificationCenter = s1.getNotificationCenter();
                                                                    Long valueOf = Long.valueOf(j7);
                                                                    Integer valueOf2 = Integer.valueOf((int) r3);
                                                                    Object[] objArr = new Object[6];
                                                                    objArr[r3] = arrayList15;
                                                                    objArr[i39] = valueOf;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    objArr[2] = bool;
                                                                    objArr[3] = bool;
                                                                    objArr[4] = bool;
                                                                    objArr[5] = valueOf2;
                                                                    notificationCenter.k(or7.v, objArr);
                                                                    if (!z77.c5(z77Var9.k) || z77Var9.a5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(z77.B0(z77Var9.k));
                                                                        TLRPC.Message message6 = z77Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = z77Var9.P0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new aq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(z77.B0(z77Var9.k));
                                                                        tL_deleteWelcomeMessage.id = z77Var9.P0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new aq0(r3));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList7 = arrayList9;
                                                    if (j9 == 0) {
                                                    }
                                                    if (arrayList11.isEmpty()) {
                                                    }
                                                    size3 = arrayList8.size();
                                                    i40 = r3;
                                                    while (i40 < size3) {
                                                    }
                                                } else {
                                                    long j11 = e;
                                                    int i46 = 0;
                                                    int i47 = 1;
                                                    while (i47 >= 0) {
                                                        ArrayList arrayList17 = new ArrayList();
                                                        int i48 = i46;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i48 >= sparseArrayArr2[i47].size()) {
                                                                break;
                                                            }
                                                            arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                            i48++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            arrayList6 = new ArrayList();
                                                            int i49 = i46;
                                                            while (i49 < sparseArrayArr2[i47].size()) {
                                                                z77 z77Var10 = (z77) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = z77Var10.k.random_id;
                                                                if (j12 != 0 && z77Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        fg7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            hdVar2 = hdVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                hdVar2.S = ue6.M0(2131751453, null);
                                            } else {
                                                hdVar2.S = ue6.a0(null, null, 2131751476, ue6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            hdVar2 = hdVar5;
                                            hdVar2.S = ue6.M0(2131743478, null);
                                        } else {
                                            hdVar2 = hdVar5;
                                            str2 = null;
                                            hdVar2.S = ue6.a0(null, null, 2131743479, ue6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            hdVar2.U = ue6.M0(2131754078, null);
                                                        } else {
                                                            hdVar2.U = ue6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        hdVar2.U = ue6.M0((z77Var == null || !z77.c3(z77Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        hdVar2.U = ue6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    hdVar2.U = ue6.a0("DeleteMessagesTextGroup", null, 2131751478, ue6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    hdVar2.U = gl.T2(ue6.a0("DeleteMessagesText", null, 2131751479, ue6.G(i34, "messages", new Object[0]), rgc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                hdVar2.U = ue6.a0(null, null, 2131751477, ue6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                hdVar2.U = ue6.M0(2131754078, null);
                                            } else {
                                                hdVar2.U = ue6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            hdVar2.U = ue6.M0(2131754048, str2);
                                        } else {
                                            hdVar2.U = ue6.M0(2131754049, str2);
                                        }
                                        if (z77Var == null) {
                                            z13 = z77Var.u3() && !z77.l3(z77Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) z77Var.k.media).until_date * 1000;
                                                str3 = ue6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    z77 z77Var7 = (z77) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = z77Var7.u3() && !z77.l3(z77Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) z77Var7.k.media).until_date * 1000;
                                                        str3 = ue6.D0().t0().format(new Date(j6));
                                                        z23 = System.currentTimeMillis() < j6;
                                                    } else {
                                                        z23 = z24;
                                                    }
                                                }
                                            }
                                            z13 = z23;
                                        } else {
                                            z13 = false;
                                            str3 = null;
                                        }
                                        TimeUnit timeUnit = TimeUnit.HOURS;
                                        if (z6) {
                                            AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                            r8 = 0;
                                            r8 = 0;
                                            r8 = 0;
                                            if (z22) {
                                                int g = (int) fg7.s1(i36).l4.h.g(timeUnit);
                                                hdVar2.S = ue6.M0(2131743974, null);
                                                hdVar2.U = gl.T2(ue6.a0(null, null, 2131743973, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(ue6.M0(2131743976, null), edVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(ue6.M0(z12 ? 2131746035 : 2131751555, null), edVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                hdVar2.S = ue6.M0(2131753464, null);
                                                hdVar2.U = gl.T2(ue6.a0(null, null, 2131753465, str3));
                                                alertDialog$Builder4.h(ue6.M0(2131751555, null), edVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) fg7.s1(i36).l4.h.g(timeUnit);
                                            r8 = 0;
                                            hdVar2.S = ue6.M0(2131743977, null);
                                            hdVar2.U = gl.T2(ue6.a0(null, null, 2131743975, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(ue6.M0(2131743976, null), edVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(ue6.M0(2131752562, r8), r8);
                                        hdVar2.O = new DialogInterface.OnDismissListener() { // from class: zg
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                vm1 vm1Var22 = vm1Var;
                                                switch (b22) {
                                                    case 0:
                                                        vm1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (vm1Var22 != null) {
                                                            vm1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (vm1Var22 != null) {
                                                            vm1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(hdVar2);
                                        textView = (TextView) hdVar2.c(-1);
                                        if (textView != null) {
                                            cub.X(textView, etb.q7, r8);
                                        }
                                        textView2 = (TextView) hdVar2.c(-3);
                                        if (textView2 == null) {
                                            hdVar2.u0.setPadding(gl.M(12.0f), gl.M(0.0f), gl.M(8.0f), gl.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) hdVar2.u0.getLayoutParams()).topMargin = gl.M(-8.0f);
                                            cub.X(textView2, etb.q7, null);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    z7 = z20;
                                }
                                z8 = false;
                                if (chat != null) {
                                }
                                i5 = i17;
                                if (z15) {
                                }
                                hdVar = hdVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                hd hdVar52 = hdVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                ed edVar2 = new ed() { // from class: bh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // ed
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void r(hd hdVar6, int i372) {
                                        SparseArray[] sparseArrayArr2;
                                        ArrayList arrayList6;
                                        int i382;
                                        long j52;
                                        char c;
                                        ArrayList arrayList7;
                                        ?? r3;
                                        ArrayList arrayList8;
                                        long j62;
                                        int i39;
                                        int size3;
                                        int i40;
                                        long j7;
                                        TLRPC.Peer peer;
                                        long j8;
                                        boolean z232 = z12;
                                        int i41 = i362;
                                        long e = z232 ? dgc.h(i41).e() : j42;
                                        z77 z77Var72 = z77Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (z77Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            u77 u77Var2 = u77Var;
                                            if (u77Var2 != null) {
                                                ArrayList arrayList12 = u77Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    z77 z77Var8 = (z77) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (z77.c3(z77Var8.k)) {
                                                        arrayList10.add(z77Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(z77Var8.e1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (z77Var8.k.random_id != 0 && z77Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(z77Var8.k.random_id));
                                                                arrayList9 = arrayList13;
                                                            }
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                    }
                                                    j8 = e;
                                                    i44++;
                                                    e = j8;
                                                    i41 = i45;
                                                }
                                                i382 = i41;
                                                j52 = e;
                                            } else {
                                                i382 = i41;
                                                j52 = e;
                                                c = 0;
                                                if (z77.c3(z77Var72.k)) {
                                                    arrayList10.add(z77Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(z77Var72.e1()));
                                                    if (encryptedChat2 != null && z77Var72.k.random_id != 0 && z77Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(z77Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = z77Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            fg7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
                                                        } else {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                        }
                                                        size3 = arrayList8.size();
                                                        i40 = r3;
                                                        while (i40 < size3) {
                                                            Object obj = arrayList8.get(i40);
                                                            i40++;
                                                            z77 z77Var9 = (z77) obj;
                                                            fg7 s1 = fg7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(z77Var9.e1()));
                                                            if (j62 == 0 || !bh3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = ae2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            vi7 messagesStorage = s1.getMessagesStorage();
                                                            int P0 = z77Var9.P0();
                                                            messagesStorage.getClass();
                                                            fl6 fl6Var = new fl6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(P0));
                                                            fl6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new kd7((Object) messagesStorage, (Object) fl6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().P0(j62, arrayList15, true, true, z77.c5(z77Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().T1(j62, j7, arrayList15, null);
                                                            or7 notificationCenter = s1.getNotificationCenter();
                                                            Long valueOf = Long.valueOf(j7);
                                                            Integer valueOf2 = Integer.valueOf((int) r3);
                                                            Object[] objArr = new Object[6];
                                                            objArr[r3] = arrayList15;
                                                            objArr[i39] = valueOf;
                                                            Boolean bool = Boolean.FALSE;
                                                            objArr[2] = bool;
                                                            objArr[3] = bool;
                                                            objArr[4] = bool;
                                                            objArr[5] = valueOf2;
                                                            notificationCenter.k(or7.v, objArr);
                                                            if (!z77.c5(z77Var9.k) || z77Var9.a5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(z77.B0(z77Var9.k));
                                                                TLRPC.Message message6 = z77Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = z77Var9.P0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new aq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(z77.B0(z77Var9.k));
                                                                tL_deleteWelcomeMessage.id = z77Var9.P0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new aq0(r3));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList9;
                                            if (j9 == 0) {
                                            }
                                            if (arrayList11.isEmpty()) {
                                            }
                                            size3 = arrayList8.size();
                                            i40 = r3;
                                            while (i40 < size3) {
                                            }
                                        } else {
                                            long j11 = e;
                                            int i46 = 0;
                                            int i47 = 1;
                                            while (i47 >= 0) {
                                                ArrayList arrayList17 = new ArrayList();
                                                int i48 = i46;
                                                while (true) {
                                                    sparseArrayArr2 = sparseArrayArr;
                                                    if (i48 >= sparseArrayArr2[i47].size()) {
                                                        break;
                                                    }
                                                    arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                    i48++;
                                                }
                                                if (encryptedChat2 != null) {
                                                    arrayList6 = new ArrayList();
                                                    int i49 = i46;
                                                    while (i49 < sparseArrayArr2[i47].size()) {
                                                        z77 z77Var10 = (z77) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = z77Var10.k.random_id;
                                                        if (j12 != 0 && z77Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                fg7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                sparseArrayArr2[i47].clear();
                                                i47--;
                                                i46 = i51;
                                            }
                                        }
                                        runnable.run();
                                    }
                                };
                                if (z12) {
                                }
                                if (z12) {
                                }
                                if (z77Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(ue6.M0(2131752562, r8), r8);
                                hdVar2.O = new DialogInterface.OnDismissListener() { // from class: zg
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        vm1 vm1Var22 = vm1Var;
                                        switch (b22) {
                                            case 0:
                                                vm1Var22.run();
                                                break;
                                            case 1:
                                                if (vm1Var22 != null) {
                                                    vm1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (vm1Var22 != null) {
                                                    vm1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(hdVar2);
                                textView = (TextView) hdVar2.c(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) hdVar2.c(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static hd z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = ue6.M0(2131748460, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131748461, null);
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131748463, null), new od(launchActivity, (byte) 2));
                                return hdVar;
                            }
                        }
