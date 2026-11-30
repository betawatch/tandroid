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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fx8 extends e implements ap7 {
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
    public l99 b;
    public boolean b0;
    public dx8 c;
    public boolean c0;
    public AnimatorSet d;
    public final kqb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public ex8 s;
    public l82 w;
    public int x;
    public int y;

    public fx8(Bundle bundle, kqb kqbVar) {
        super(bundle);
        this.e = kqbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.h7));
        hashSet.add(Integer.valueOf(pqb.g7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = dr7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new cx8(this, p));
        kqb kqbVar = this.e;
        l82 l82Var = new l82(context, null, false, kqbVar);
        this.w = l82Var;
        l82Var.setOccupyStatusBar(!gl.P1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(uv2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
            pp4.q(this.w.getAvatarImageView(), f, false, true, kqbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        vna vnaVar = this.simpleActionBar;
        if (this.n) {
            vnaVar.setSubtitle(sc6.M0(2131747614, null));
            this.simpleActionBar.u(sc6.M0(2131745666, null));
        } else {
            vnaVar.setSubtitle(sc6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        l99 l99Var2 = this.b;
        dx8 dx8Var = new dx8(this, context);
        this.c = dx8Var;
        l99Var2.setAdapter(dx8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new zr((byte) 14));
        this.b.setOnItemClickListener(new ir((ap7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 7);
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.b, 0, new Class[]{ldc.class}, new String[]{"statusColor"}, (Drawable[]) null, ka2Var, pqb.y6));
        arrayList.add(new prb(this.b, 0, new Class[]{ldc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(String str) {
        this.c0 = true;
        ce7.s1(this.currentAccount).X3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        ex8 ex8Var = this.s;
        if (ex8Var != null) {
            ex8Var.l();
        }
    }

    public final void l0(int i, int i2, String str) {
        ce7.s1(this.currentAccount).X3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        dx8 dx8Var = this.c;
        if (dx8Var != null) {
            dx8Var.g(this.J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(Context context, String str, View view, int i) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            kqb kqbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                String M0 = sc6.M0(2131745821, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745822, null);
                alertDialog$Builder.j(sc6.M0(2131745837, null), new ax8(this, str));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new vr7(bundle, kqbVar));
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
                    SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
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
                    yc4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: bx8
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        fx8 fx8Var = this.b;
                        switch (b2) {
                            case 0:
                                dx8 dx8Var = fx8Var.c;
                                if (dx8Var != null) {
                                    dx8Var.g(fx8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                dx8 dx8Var2 = fx8Var.c;
                                if (dx8Var2 != null) {
                                    dx8Var2.g(fx8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                dx8 dx8Var3 = fx8Var.c;
                                if (dx8Var3 != null) {
                                    dx8Var3.g(fx8Var.K);
                                    break;
                                }
                                break;
                            default:
                                dx8 dx8Var4 = fx8Var.c;
                                if (dx8Var4 != null) {
                                    dx8Var4.g(fx8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = ij.a;
                long j = this.f;
                showDialog(ij.V(parentActivity, j, this.h, j != 0 ? uv6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                lnb lnbVar = (lnb) view;
                boolean z = !lnbVar.e.h;
                this.r = z;
                lnbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    v89 v89Var = (v89) this.b.U(this.b.getChildAt(i3));
                    int i4 = v89Var.f;
                    View view2 = v89Var.a;
                    int b3 = v89Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((kg5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((gpb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((xnb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((nnb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((q49) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((lnb) view2).e(arrayList, this.r);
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
                this.d.addListener(new la8(this, (byte) 22));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                lnb lnbVar2 = (lnb) view;
                Switch r3 = lnbVar2.e;
                ce7.s1(this.currentAccount).X3.edit().putBoolean(b00.i("content_preview_", str), !r3.h).apply();
                lnbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(ij.V(getParentActivity(), this.f, this.h, b00.i("calls_vibrate_", str), new Runnable(this) { // from class: bx8
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        fx8 fx8Var = this.b;
                        switch (b22) {
                            case 0:
                                dx8 dx8Var = fx8Var.c;
                                if (dx8Var != null) {
                                    dx8Var.g(fx8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                dx8 dx8Var2 = fx8Var.c;
                                if (dx8Var2 != null) {
                                    dx8Var2.g(fx8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                dx8 dx8Var3 = fx8Var.c;
                                if (dx8Var3 != null) {
                                    dx8Var3.g(fx8Var.K);
                                    break;
                                }
                                break;
                            default:
                                dx8 dx8Var4 = fx8Var.c;
                                if (dx8Var4 != null) {
                                    dx8Var4.g(fx8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(ij.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: bx8
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        fx8 fx8Var = this.b;
                        switch (b22) {
                            case 0:
                                dx8 dx8Var = fx8Var.c;
                                if (dx8Var != null) {
                                    dx8Var.g(fx8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                dx8 dx8Var2 = fx8Var.c;
                                if (dx8Var2 != null) {
                                    dx8Var2.g(fx8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                dx8 dx8Var3 = fx8Var.c;
                                if (dx8Var3 != null) {
                                    dx8Var3.g(fx8Var.K);
                                    break;
                                }
                                break;
                            default:
                                dx8 dx8Var4 = fx8Var.c;
                                if (dx8Var4 != null) {
                                    dx8Var4.g(fx8Var.W);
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
                        showDialog(ij.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: bx8
                            public final /* synthetic */ fx8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                fx8 fx8Var = this.b;
                                switch (b22) {
                                    case 0:
                                        dx8 dx8Var = fx8Var.c;
                                        if (dx8Var != null) {
                                            dx8Var.g(fx8Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        dx8 dx8Var2 = fx8Var.c;
                                        if (dx8Var2 != null) {
                                            dx8Var2.g(fx8Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        dx8 dx8Var3 = fx8Var.c;
                                        if (dx8Var3 != null) {
                                            dx8Var3.g(fx8Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        dx8 dx8Var4 = fx8Var.c;
                                        if (dx8Var4 != null) {
                                            dx8Var4.g(fx8Var.W);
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
                    ce7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((q49) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((q49) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    ce7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((q49) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((q49) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    lnb lnbVar3 = (lnb) view;
                    boolean z2 = lnbVar3.e.h;
                    boolean z3 = !z2;
                    lnbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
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
                SharedPreferences sharedPreferences2 = ce7.s1(this.currentAccount).X3;
                int g = uv6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = uv6.g("smart_delay_", str, sharedPreferences2, ep7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                ax8 ax8Var = new ax8(this, str);
                Pattern pattern2 = ij.a;
                if (parentActivity2 != null) {
                    int i5 = pqb.j5;
                    if (kqbVar != null) {
                        w0 = kqbVar.f(i5);
                        w02 = kqbVar.f(pqb.h5);
                        kqbVar.f(pqb.Aj);
                        kqbVar.f(pqb.Ej);
                        kqbVar.f(pqb.E8);
                        kqbVar.f(pqb.G8);
                        kqbVar.f(pqb.i6);
                        w03 = kqbVar.f(pqb.Ji);
                        w04 = kqbVar.f(pqb.Fi);
                        w05 = kqbVar.f(pqb.Hi);
                    } else {
                        w0 = pqb.w0(null, i5, false);
                        w02 = pqb.w0(null, pqb.h5, false);
                        pqb.w0(null, pqb.Aj, false);
                        pqb.w0(null, pqb.Ej, false);
                        pqb.w0(null, pqb.E8, false);
                        pqb.w0(null, pqb.G8, false);
                        pqb.w0(null, pqb.i6, false);
                        w03 = pqb.w0(null, pqb.Ji, false);
                        w04 = pqb.w0(null, pqb.Fi, false);
                        w05 = pqb.w0(null, pqb.Hi, false);
                    }
                    int i6 = w04;
                    int i7 = w05;
                    wbd wbdVar = new wbd(parentActivity2, kqbVar);
                    ((nx0) wbdVar.b).w0 = false;
                    si siVar = new si(parentActivity2, kqbVar);
                    siVar.setMinValue(0);
                    siVar.setMaxValue(10);
                    siVar.setTextColor(w0);
                    siVar.setValue(r9 - 1);
                    siVar.setWrapSelectorWheel(false);
                    siVar.setFormatter(new e((byte) 28));
                    ti tiVar = new ti(parentActivity2, kqbVar);
                    tiVar.setMinValue(0);
                    tiVar.setMaxValue(10);
                    tiVar.setTextColor(w0);
                    tiVar.setValue((g2 / 60) - 1);
                    tiVar.setWrapSelectorWheel(false);
                    tiVar.setFormatter(new e((byte) 29));
                    cs7 cs7Var = new cs7(parentActivity2, kqbVar);
                    cs7Var.setMinValue(0);
                    cs7Var.setMaxValue(0);
                    cs7Var.setTextColor(w0);
                    cs7Var.setValue(0);
                    cs7Var.setWrapSelectorWheel(false);
                    cs7Var.setFormatter(new ag((byte) 0));
                    zh zhVar = new zh(parentActivity2, siVar, tiVar, cs7Var, (byte) 5);
                    zhVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(sc6.M0(2131747840, null));
                    textView2.setTextColor(w0);
                    ks2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    wb wbVar = new wb(parentActivity2, (byte) 5);
                    linearLayout.addView(siVar, que.l(0.4f, 0, ep7.s4));
                    linearLayout.addView(cs7Var, que.p(0, -2, 0.2f, 16));
                    linearLayout.addView(tiVar, que.l(0.4f, 0, ep7.s4));
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(w03);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    int M = gl.M(8.0f);
                    wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, i6, i7, i7));
                    wbVar.setText(sc6.M0(2131753851, null));
                    zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                    ag agVar = new ag((byte) 18);
                    siVar.setOnValueChangedListener(agVar);
                    tiVar.setOnValueChangedListener(agVar);
                    wbVar.setOnClickListener(new bg((Object) siVar, (Object) tiVar, (Object) ax8Var, (Object) wbdVar, (byte) 0));
                    nx0 nx0Var = (nx0) wbdVar.b;
                    nx0Var.O = zhVar;
                    nx0Var.show();
                    nx0Var.s0(w02);
                    nx0Var.K(w02);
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? sc6.M0(2131751556, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? sc6.M0(2131745000, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
        String p = dr7.p(this.f, this.h, false);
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
        dx8 dx8Var = this.c;
        if (dx8Var != null) {
            dx8Var.g(i == 13 ? this.S : this.H);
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
        if (fg3.D(j)) {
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
        if (fg3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (fg3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (fg3.y(j)) {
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
        if (fg3.y(j)) {
            TLRPC.Chat M0 = ce7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (fd2.T(M0) && !M0.megagroup) {
                z = true;
                if (!fg3.B(j) || z) {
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
                if (fg3.D(j)) {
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
                boolean x = dr7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
                    String p = dr7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = uv6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = dr7.n(this.currentAccount).x(this.f, null, false, false);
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
                ep7.f(this.currentAccount).b(this, ep7.f0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (fg3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (fg3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = dr7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        ep7.f(this.currentAccount).b(this, ep7.f0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = dr7.p(this.f, this.h, false);
            ce7.s1(this.currentAccount).X3.edit().putBoolean("custom_" + p, true).apply();
        }
        ep7.f(this.currentAccount).n(this, ep7.f0);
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
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gl.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, que.e(42, 42, 53));
        }
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
