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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rz8 extends e implements jr7 {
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
    public tb9 b;
    public boolean b0;
    public pz8 c;
    public boolean c0;
    public AnimatorSet d;
    public final ysb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public qz8 s;
    public g92 w;
    public int x;
    public int y;

    public rz8(Bundle bundle, ysb ysbVar) {
        super(bundle);
        this.e = ysbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.h7));
        hashSet.add(Integer.valueOf(ctb.g7));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = ot7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new oz8(this, p));
        ysb ysbVar = this.e;
        g92 g92Var = new g92(context, null, false, ysbVar);
        this.w = g92Var;
        g92Var.setOccupyStatusBar(!gl.P1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(pw2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
            rq4.q(this.w.getAvatarImageView(), f, false, true, ysbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        kqa kqaVar = this.simpleActionBar;
        if (this.n) {
            kqaVar.setSubtitle(ve6.M0(2131747614, null));
            this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        } else {
            kqaVar.setSubtitle(ve6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        tb9 tb9Var2 = this.b;
        pz8 pz8Var = new pz8(this, context);
        this.c = pz8Var;
        tb9Var2.setAdapter(pz8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new yr((byte) 14));
        this.b.setOnItemClickListener(new hr((jr7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 7);
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
        arrayList.add(new cub(this.b, 0, new Class[]{xfc.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, ctb.y6));
        arrayList.add(new cub(this.b, 0, new Class[]{xfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, ctb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0(String str) {
        this.c0 = true;
        fg7.s1(this.currentAccount).X3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        qz8 qz8Var = this.s;
        if (qz8Var != null) {
            qz8Var.m();
        }
    }

    public final void m0(int i, int i2, String str) {
        fg7.s1(this.currentAccount).X3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        pz8 pz8Var = this.c;
        if (pz8Var != null) {
            pz8Var.g(this.J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0(Context context, String str, View view, int i) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            ysb ysbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                String M0 = ve6.M0(2131745821, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131745822, null);
                alertDialog$Builder.j(ve6.M0(2131745837, null), new mz8(this, str));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new hu7(bundle, ysbVar));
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
                    SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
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
                    ae4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: nz8
                    public final /* synthetic */ rz8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        rz8 rz8Var = this.b;
                        switch (b2) {
                            case 0:
                                pz8 pz8Var = rz8Var.c;
                                if (pz8Var != null) {
                                    pz8Var.g(rz8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                pz8 pz8Var2 = rz8Var.c;
                                if (pz8Var2 != null) {
                                    pz8Var2.g(rz8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                pz8 pz8Var3 = rz8Var.c;
                                if (pz8Var3 != null) {
                                    pz8Var3.g(rz8Var.K);
                                    break;
                                }
                                break;
                            default:
                                pz8 pz8Var4 = rz8Var.c;
                                if (pz8Var4 != null) {
                                    pz8Var4.g(rz8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = ij.a;
                long j = this.f;
                showDialog(ij.V(parentActivity, j, this.h, j != 0 ? sw6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                zpb zpbVar = (zpb) view;
                boolean z = !zpbVar.e.h;
                this.r = z;
                zpbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    db9 db9Var = (db9) this.b.U(this.b.getChildAt(i3));
                    int i4 = db9Var.f;
                    View view2 = db9Var.a;
                    int b3 = db9Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((mi5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((trb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((lqb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((bqb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((y69) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((zpb) view2).e(arrayList, this.r);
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
                this.d.addListener(new ta8(this, (byte) 24));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                zpb zpbVar2 = (zpb) view;
                Switch r3 = zpbVar2.e;
                fg7.s1(this.currentAccount).X3.edit().putBoolean(m00.i("content_preview_", str), !r3.h).apply();
                zpbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(ij.V(getParentActivity(), this.f, this.h, m00.i("calls_vibrate_", str), new Runnable(this) { // from class: nz8
                    public final /* synthetic */ rz8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        rz8 rz8Var = this.b;
                        switch (b22) {
                            case 0:
                                pz8 pz8Var = rz8Var.c;
                                if (pz8Var != null) {
                                    pz8Var.g(rz8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                pz8 pz8Var2 = rz8Var.c;
                                if (pz8Var2 != null) {
                                    pz8Var2.g(rz8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                pz8 pz8Var3 = rz8Var.c;
                                if (pz8Var3 != null) {
                                    pz8Var3.g(rz8Var.K);
                                    break;
                                }
                                break;
                            default:
                                pz8 pz8Var4 = rz8Var.c;
                                if (pz8Var4 != null) {
                                    pz8Var4.g(rz8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(ij.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: nz8
                    public final /* synthetic */ rz8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        rz8 rz8Var = this.b;
                        switch (b22) {
                            case 0:
                                pz8 pz8Var = rz8Var.c;
                                if (pz8Var != null) {
                                    pz8Var.g(rz8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                pz8 pz8Var2 = rz8Var.c;
                                if (pz8Var2 != null) {
                                    pz8Var2.g(rz8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                pz8 pz8Var3 = rz8Var.c;
                                if (pz8Var3 != null) {
                                    pz8Var3.g(rz8Var.K);
                                    break;
                                }
                                break;
                            default:
                                pz8 pz8Var4 = rz8Var.c;
                                if (pz8Var4 != null) {
                                    pz8Var4.g(rz8Var.W);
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
                        showDialog(ij.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: nz8
                            public final /* synthetic */ rz8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                rz8 rz8Var = this.b;
                                switch (b22) {
                                    case 0:
                                        pz8 pz8Var = rz8Var.c;
                                        if (pz8Var != null) {
                                            pz8Var.g(rz8Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        pz8 pz8Var2 = rz8Var.c;
                                        if (pz8Var2 != null) {
                                            pz8Var2.g(rz8Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        pz8 pz8Var3 = rz8Var.c;
                                        if (pz8Var3 != null) {
                                            pz8Var3.g(rz8Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        pz8 pz8Var4 = rz8Var.c;
                                        if (pz8Var4 != null) {
                                            pz8Var4.g(rz8Var.W);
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
                    fg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((y69) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((y69) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    fg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((y69) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((y69) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    zpb zpbVar3 = (zpb) view;
                    boolean z2 = zpbVar3.e.h;
                    boolean z3 = !z2;
                    zpbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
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
                SharedPreferences sharedPreferences2 = fg7.s1(this.currentAccount).X3;
                int g = sw6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = sw6.g("smart_delay_", str, sharedPreferences2, nr7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                mz8 mz8Var = new mz8(this, str);
                Pattern pattern2 = ij.a;
                if (parentActivity2 != null) {
                    int i5 = ctb.j5;
                    if (ysbVar != null) {
                        w0 = ysbVar.g(i5);
                        w02 = ysbVar.g(ctb.h5);
                        ysbVar.g(ctb.Aj);
                        ysbVar.g(ctb.Ej);
                        ysbVar.g(ctb.E8);
                        ysbVar.g(ctb.G8);
                        ysbVar.g(ctb.i6);
                        w03 = ysbVar.g(ctb.Ji);
                        w04 = ysbVar.g(ctb.Fi);
                        w05 = ysbVar.g(ctb.Hi);
                    } else {
                        w0 = ctb.w0(null, i5, false);
                        w02 = ctb.w0(null, ctb.h5, false);
                        ctb.w0(null, ctb.Aj, false);
                        ctb.w0(null, ctb.Ej, false);
                        ctb.w0(null, ctb.E8, false);
                        ctb.w0(null, ctb.G8, false);
                        ctb.w0(null, ctb.i6, false);
                        w03 = ctb.w0(null, ctb.Ji, false);
                        w04 = ctb.w0(null, ctb.Fi, false);
                        w05 = ctb.w0(null, ctb.Hi, false);
                    }
                    int i6 = w04;
                    int i7 = w05;
                    red redVar = new red(parentActivity2, ysbVar);
                    ((yx0) redVar.a).u0 = false;
                    si siVar = new si(parentActivity2, ysbVar);
                    siVar.setMinValue(0);
                    siVar.setMaxValue(10);
                    siVar.setTextColor(w0);
                    siVar.setValue(r9 - 1);
                    siVar.setWrapSelectorWheel(false);
                    siVar.setFormatter(new e((byte) 28));
                    ti tiVar = new ti(parentActivity2, ysbVar);
                    tiVar.setMinValue(0);
                    tiVar.setMaxValue(10);
                    tiVar.setTextColor(w0);
                    tiVar.setValue((g2 / 60) - 1);
                    tiVar.setWrapSelectorWheel(false);
                    tiVar.setFormatter(new e((byte) 29));
                    ou7 ou7Var = new ou7(parentActivity2, ysbVar);
                    ou7Var.setMinValue(0);
                    ou7Var.setMaxValue(0);
                    ou7Var.setTextColor(w0);
                    ou7Var.setValue(0);
                    ou7Var.setWrapSelectorWheel(false);
                    ou7Var.setFormatter(new ag((byte) (null == true ? 1 : 0)));
                    zh zhVar = new zh(parentActivity2, siVar, tiVar, ou7Var, (byte) 5);
                    zhVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    zhVar.addView(frameLayout, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(ve6.M0(2131747840, null));
                    textView2.setTextColor(w0);
                    et2.s(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    zhVar.addView(linearLayout, uxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    wb wbVar = new wb(parentActivity2, (byte) 5);
                    linearLayout.addView(siVar, uxe.l(0.4f, 0, nr7.s4));
                    linearLayout.addView(ou7Var, uxe.p(0, -2, 0.2f, 16));
                    linearLayout.addView(tiVar, uxe.l(0.4f, 0, nr7.s4));
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(w03);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    int M = gl.M(8.0f);
                    wbVar.setBackgroundDrawable(ctb.i0(M, M, M, M, i6, i7, i7));
                    wbVar.setText(ve6.M0(2131753851, null));
                    zhVar.addView(wbVar, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                    ag agVar = new ag((byte) 18);
                    siVar.setOnValueChangedListener(agVar);
                    tiVar.setOnValueChangedListener(agVar);
                    wbVar.setOnClickListener(new bg((Object) siVar, (Object) tiVar, (Object) mz8Var, (Object) redVar, (byte) 0));
                    yx0 yx0Var = (yx0) redVar.a;
                    yx0Var.N = zhVar;
                    yx0Var.show();
                    yx0Var.o0(w02);
                    yx0Var.H(w02);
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? ve6.M0(2131751556, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? ve6.M0(2131745000, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        String p = ot7.p(this.f, this.h, false);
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
        pz8 pz8Var = this.c;
        if (pz8Var != null) {
            pz8Var.g(i == 13 ? this.S : this.H);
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
        if (bh3.D(j)) {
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
        if (bh3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (bh3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (bh3.y(j)) {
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
        if (bh3.y(j)) {
            TLRPC.Chat M0 = fg7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (ae2.T(M0) && !M0.megagroup) {
                z = true;
                if (!bh3.B(j) || z) {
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
                if (bh3.D(j)) {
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
                boolean x = ot7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
                    String p = ot7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = sw6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = ot7.n(this.currentAccount).x(this.f, null, false, false);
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
                nr7.f(this.currentAccount).b(this, nr7.f0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (bh3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (bh3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = ot7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        nr7.f(this.currentAccount).b(this, nr7.f0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = ot7.p(this.f, this.h, false);
            fg7.s1(this.currentAccount).X3.edit().putBoolean("custom_" + p, true).apply();
        }
        nr7.f(this.currentAccount).n(this, nr7.f0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gl.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, uxe.e(42, 42, 53));
        }
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
