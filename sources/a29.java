// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a29 extends e implements ut7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public ce9 b;
    public boolean b0;
    public y19 c;
    public boolean c0;
    public AnimatorSet d;
    public final nvb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public z19 s;
    public y92 w;
    public int x;
    public int y;

    public a29(Bundle bundle, nvb nvbVar) {
        super(bundle);
        this.e = nvbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.h7));
        hashSet.add(Integer.valueOf(svb.g7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = xv7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new x19(this, p));
        nvb nvbVar = this.e;
        y92 y92Var = new y92(context, null, false, nvbVar);
        this.w = y92Var;
        y92Var.setOccupyStatusBar(!ul.Q1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(nx2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
            vr4.q(this.w.getAvatarImageView(), f, false, true, nvbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        ata ataVar = this.simpleActionBar;
        if (this.n) {
            ataVar.setSubtitle(fg6.M0(2131747570, null));
            this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        } else {
            ataVar.setSubtitle(fg6.M0(2131751642, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        ce9 ce9Var2 = this.b;
        y19 y19Var = new y19(this, context);
        this.c = y19Var;
        ce9Var2.setAdapter(y19Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new rs((byte) 14));
        this.b.setOnItemClickListener(new as((ut7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 7);
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
        arrayList.add(new swb(this.b, 0, new Class[]{qic.class}, new String[]{"statusColor"}, (Drawable[]) null, xb2Var, svb.y6));
        arrayList.add(new swb(this.b, 0, new Class[]{qic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        qh7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        z19 z19Var = this.s;
        if (z19Var != null) {
            z19Var.h();
        }
    }

    public final void n0(int i, int i2, String str) {
        qh7.s1(this.currentAccount).Z3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        y19 y19Var = this.c;
        if (y19Var != null) {
            y19Var.g(this.J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(Context context, String str, View view, int i) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            nvb nvbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                String M0 = fg6.M0(2131745774, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131745775, null);
                alertDialog$Builder.j(fg6.M0(2131745790, null), new v19(this, str));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new pw7(bundle, nvbVar));
                return;
            }
            final byte b = 1;
            if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("ringtone_path_" + str, path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: w19
                    public final /* synthetic */ a29 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        a29 a29Var = this.b;
                        switch (b2) {
                            case 0:
                                y19 y19Var = a29Var.c;
                                if (y19Var != null) {
                                    y19Var.g(a29Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                y19 y19Var2 = a29Var.c;
                                if (y19Var2 != null) {
                                    y19Var2.g(a29Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                y19 y19Var3 = a29Var.c;
                                if (y19Var3 != null) {
                                    y19Var3.g(a29Var.K);
                                    break;
                                }
                                break;
                            default:
                                y19 y19Var4 = a29Var.c;
                                if (y19Var4 != null) {
                                    y19Var4.g(a29Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = xj.a;
                long j = this.f;
                showDialog(xj.V(parentActivity, j, this.h, j != 0 ? ez6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            byte b2 = 28;
            final byte b3 = 3;
            if (i == this.F) {
                osb osbVar = (osb) view;
                boolean z = !osbVar.e.h;
                this.r = z;
                osbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    md9 md9Var = (md9) this.b.U(this.b.getChildAt(i3));
                    int i4 = md9Var.f;
                    View view2 = md9Var.a;
                    int b4 = md9Var.b();
                    if (b4 != this.F && b4 != this.Y) {
                        if (i4 == 0) {
                            ((vj5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((iub) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((atb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((qsb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((k99) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b4 == this.G) {
                            ((osb) view2).e(arrayList, this.r);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.d = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.d.addListener(new m58(this, b2));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                osb osbVar2 = (osb) view;
                Switch r3 = osbVar2.e;
                qh7.s1(this.currentAccount).Z3.edit().putBoolean(f10.i("content_preview_", str), !r3.h).apply();
                osbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(xj.V(getParentActivity(), this.f, this.h, f10.i("calls_vibrate_", str), new Runnable(this) { // from class: w19
                    public final /* synthetic */ a29 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        a29 a29Var = this.b;
                        switch (b22) {
                            case 0:
                                y19 y19Var = a29Var.c;
                                if (y19Var != null) {
                                    y19Var.g(a29Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                y19 y19Var2 = a29Var.c;
                                if (y19Var2 != null) {
                                    y19Var2.g(a29Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                y19 y19Var3 = a29Var.c;
                                if (y19Var3 != null) {
                                    y19Var3.g(a29Var.K);
                                    break;
                                }
                                break;
                            default:
                                y19 y19Var4 = a29Var.c;
                                if (y19Var4 != null) {
                                    y19Var4.g(a29Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(xj.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: w19
                    public final /* synthetic */ a29 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        a29 a29Var = this.b;
                        switch (b22) {
                            case 0:
                                y19 y19Var = a29Var.c;
                                if (y19Var != null) {
                                    y19Var.g(a29Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                y19 y19Var2 = a29Var.c;
                                if (y19Var2 != null) {
                                    y19Var2.g(a29Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                y19 y19Var3 = a29Var.c;
                                if (y19Var3 != null) {
                                    y19Var3.g(a29Var.K);
                                    break;
                                }
                                break;
                            default:
                                y19 y19Var4 = a29Var.c;
                                if (y19Var4 != null) {
                                    y19Var4.g(a29Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.J) {
                if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(xj.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: w19
                            public final /* synthetic */ a29 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b3;
                                a29 a29Var = this.b;
                                switch (b22) {
                                    case 0:
                                        y19 y19Var = a29Var.c;
                                        if (y19Var != null) {
                                            y19Var.g(a29Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        y19 y19Var2 = a29Var.c;
                                        if (y19Var2 != null) {
                                            y19Var2.g(a29Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        y19 y19Var3 = a29Var.c;
                                        if (y19Var3 != null) {
                                            y19Var3.g(a29Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        y19 y19Var4 = a29Var.c;
                                        if (y19Var4 != null) {
                                            y19Var4.g(a29Var.W);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, this.e));
                        return;
                    }
                    return;
                }
                if (i == this.N) {
                    qh7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((k99) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((k99) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    qh7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((k99) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((k99) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    osb osbVar3 = (osb) view;
                    boolean z2 = osbVar3.e.h;
                    boolean z3 = !z2;
                    osbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
                    if (!this.b0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = qh7.s1(this.currentAccount).Z3;
                int g = ez6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = ez6.g("smart_delay_", str, sharedPreferences2, yt7.J2);
                r10 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                v19 v19Var = new v19(this, str);
                Pattern pattern2 = xj.a;
                if (parentActivity2 != null) {
                    int i5 = svb.j5;
                    if (nvbVar != null) {
                        x0 = nvbVar.g(i5);
                        x02 = nvbVar.g(svb.h5);
                        nvbVar.g(svb.yj);
                        nvbVar.g(svb.Cj);
                        nvbVar.g(svb.E8);
                        nvbVar.g(svb.G8);
                        nvbVar.g(svb.i6);
                        x03 = nvbVar.g(svb.Hi);
                        x04 = nvbVar.g(svb.Di);
                        x05 = nvbVar.g(svb.Fi);
                    } else {
                        x0 = svb.x0(null, i5, false);
                        x02 = svb.x0(null, svb.h5, false);
                        svb.x0(null, svb.yj, false);
                        svb.x0(null, svb.Cj, false);
                        svb.x0(null, svb.E8, false);
                        svb.x0(null, svb.G8, false);
                        svb.x0(null, svb.i6, false);
                        x03 = svb.x0(null, svb.Hi, false);
                        x04 = svb.x0(null, svb.Di, false);
                        x05 = svb.x0(null, svb.Fi, false);
                    }
                    int i6 = x04;
                    int i7 = x05;
                    in6 in6Var = new in6(parentActivity2, nvbVar);
                    ((qy0) in6Var.a).u0 = false;
                    hj hjVar = new hj(parentActivity2, nvbVar);
                    hjVar.setMinValue(0);
                    hjVar.setMaxValue(10);
                    hjVar.setTextColor(x0);
                    hjVar.setValue(r10 - 1);
                    hjVar.setWrapSelectorWheel(false);
                    hjVar.setFormatter(new e(b2));
                    ij ijVar = new ij(parentActivity2, nvbVar);
                    ijVar.setMinValue(0);
                    ijVar.setMaxValue(10);
                    ijVar.setTextColor(x0);
                    ijVar.setValue((g2 / 60) - 1);
                    ijVar.setWrapSelectorWheel(false);
                    ijVar.setFormatter(new kuf());
                    ww7 ww7Var = new ww7(parentActivity2, nvbVar);
                    ww7Var.setMinValue(0);
                    ww7Var.setMaxValue(0);
                    ww7Var.setTextColor(x0);
                    ww7Var.setValue(0);
                    ww7Var.setWrapSelectorWheel(false);
                    ww7Var.setFormatter(new pg((byte) (null == true ? 1 : 0)));
                    oi oiVar = new oi(parentActivity2, hjVar, ijVar, ww7Var, (byte) 5);
                    oiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    oiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(fg6.M0(2131747796, null));
                    textView2.setTextColor(x0);
                    gu2.s(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new r8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    zb zbVar = new zb(parentActivity2, (byte) 5);
                    linearLayout.addView(hjVar, n0f.l(0.4f, 0, yt7.s4));
                    linearLayout.addView(ww7Var, n0f.p(0, -2, 0.2f, 16));
                    linearLayout.addView(ijVar, n0f.l(0.4f, 0, yt7.s4));
                    zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    zbVar.setGravity(17);
                    zbVar.setTextColor(x03);
                    zbVar.setTextSize(1, 14.0f);
                    zbVar.setTypeface(ul.o());
                    int M = ul.M(8.0f);
                    zbVar.setBackgroundDrawable(svb.i0(M, M, M, M, i6, i7, i7));
                    zbVar.setText(fg6.M0(2131753851, null));
                    oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                    pg pgVar = new pg((byte) 18);
                    hjVar.setOnValueChangedListener(pgVar);
                    ijVar.setOnValueChangedListener(pgVar);
                    zbVar.setOnClickListener(new qg((Object) hjVar, (Object) ijVar, (Object) v19Var, (Object) in6Var, (byte) 0));
                    qy0 qy0Var = (qy0) in6Var.a;
                    qy0Var.N = oiVar;
                    qy0Var.show();
                    qy0Var.o0(x02);
                    qy0Var.G(x02);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        Ringtone ringtone;
        if (i2 != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        String str = null;
        if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? fg6.M0(2131751557, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? fg6.M0(2131744953, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
        String p = xv7.p(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + p, str);
                edit.putString("sound_path_" + p, uri.toString());
            } else {
                edit.putString("sound_" + p, "NoSound");
                edit.putString("sound_path_" + p, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + p, str);
                edit.putString("ringtone_path_" + p, uri.toString());
            } else {
                edit.putString("ringtone_" + p, "NoSound");
                edit.putString("ringtone_path_" + p, "NoSound");
            }
        }
        edit.apply();
        y19 y19Var = this.c;
        if (y19Var != null) {
            y19Var.g(i == 13 ? this.S : this.H);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        long j = this.f;
        if (ai3.D(j)) {
            ArrayList arrayList = getMediaDataController().j1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((TLRPC.TL_topPeer) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
                    this.b0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.a0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.a0 = 2;
            this.E = 1;
            i = 2;
        } else {
            this.y = -1;
            this.E = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.a0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.a0 = i + 2;
            this.F = i3;
        } else {
            this.F = -1;
        }
        this.Q = -1;
        if (ai3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (ai3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (ai3.y(j)) {
            int i7 = this.a0;
            this.a0 = i7 + 1;
            this.J = i7;
        } else {
            this.J = -1;
        }
        int i8 = this.a0;
        this.K = i8;
        this.a0 = i8 + 2;
        this.L = i8 + 1;
        if (ai3.y(j)) {
            TLRPC.Chat M0 = qh7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (se2.T(M0) && !M0.megagroup) {
                z = true;
                if (!ai3.B(j) || z) {
                    this.M = -1;
                    this.N = -1;
                    this.O = -1;
                    this.P = -1;
                } else {
                    int i9 = this.a0;
                    this.M = i9;
                    this.N = i9 + 1;
                    this.O = i9 + 2;
                    this.a0 = i9 + 4;
                    this.P = i9 + 3;
                }
                if (ai3.D(j)) {
                    this.R = -1;
                    this.T = -1;
                    this.S = -1;
                    this.U = -1;
                } else {
                    int i10 = this.a0;
                    this.R = i10;
                    this.T = i10 + 1;
                    this.S = i10 + 2;
                    this.a0 = i10 + 4;
                    this.U = i10 + 3;
                }
                int i11 = this.a0;
                this.V = i11;
                this.W = i11 + 1;
                int i12 = i11 + 3;
                this.a0 = i12;
                this.X = i11 + 2;
                if (z2) {
                    this.Y = i12;
                    this.a0 = i11 + 5;
                    this.Z = i11 + 4;
                } else {
                    this.Y = -1;
                    this.Z = -1;
                }
                boolean x = xv7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
                    String p = xv7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = ez6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = xv7.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (g == 1) {
                        this.r = true;
                    } else if (g == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                yt7.f(this.currentAccount).b(this, yt7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (ai3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (ai3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = xv7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        yt7.f(this.currentAccount).b(this, yt7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = xv7.p(this.f, this.h, false);
            qh7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + p, true).apply();
        }
        yt7.f(this.currentAccount).n(this, yt7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        ul.x3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - ul.M(42.0f)) / 2) + this.mSystemInsets.b, ul.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ul.D2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, n0f.e(42, 42, 53));
        }
        ul.x3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - ul.M(42.0f)) / 2) + this.mSystemInsets.b, ul.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
