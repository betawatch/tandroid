// default package

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o61 implements kf7, x2e {
    public static final u41 f = new u41();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o61(i38 i38Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        gr6 gr6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = i38Var;
        Context context = i38Var.a;
        ArrayList arrayList3 = i38Var.G;
        ArrayList arrayList4 = i38Var.c;
        ArrayList arrayList5 = i38Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = b36.a(context, i38Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = i38Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(i38Var.e).setContentText(i38Var.f).setContentInfo(null).setContentIntent(i38Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(i38Var.i).setProgress(i38Var.n, i38Var.o, i38Var.p);
        IconCompat iconCompat = i38Var.h;
        builder.setLargeIcon(iconCompat == null ? null : rcf.a(iconCompat, context));
        builder.setSubText(i38Var.m).setUsesChronometer(false).setPriority(i38Var.j);
        ArrayList arrayList6 = i38Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            x28 x28Var = (x28) obj;
            IconCompat a = x28Var.a();
            byte b = x28Var.f;
            boolean z = x28Var.d;
            Bundle bundle = x28Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? rcf.a(a, context2) : context2, x28Var.h, x28Var.i);
            jq9[] jq9VarArr = x28Var.c;
            if (jq9VarArr != null) {
                RemoteInput[] a2 = jq9.a(jq9VarArr);
                int length = a2.length;
                int i6 = 0;
                while (i6 < length) {
                    RemoteInput[] remoteInputArr = a2;
                    builder2.addRemoteInput(remoteInputArr[i6]);
                    i6++;
                    a2 = remoteInputArr;
                }
            }
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                gk0.n(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                hq.A(builder2, b);
            }
            if (i7 >= 29) {
                ue.A(builder2);
            }
            if (i7 >= 31) {
                m00.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", x28Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = i38Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(i38Var.k);
        ((Notification.Builder) this.c).setLocalOnly(i38Var.t);
        ((Notification.Builder) this.c).setGroup(i38Var.q);
        ((Notification.Builder) this.c).setSortKey(i38Var.s);
        ((Notification.Builder) this.c).setGroupSummary(i38Var.r);
        this.a = i38Var.C;
        ((Notification.Builder) this.c).setCategory(i38Var.u);
        ((Notification.Builder) this.c).setColor(i38Var.w);
        ((Notification.Builder) this.c).setVisibility(i38Var.x);
        ((Notification.Builder) this.c).setPublicVersion(null);
        ((Notification.Builder) this.c).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                int size2 = arrayList4.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    wm8 wm8Var = (wm8) obj2;
                    CharSequence charSequence = wm8Var.a;
                    String str2 = wm8Var.c;
                    if (str2 == null) {
                        if (charSequence != null) {
                            str2 = "name:" + ((Object) charSequence);
                        } else {
                            str2 = "";
                        }
                    }
                    arrayList2.add(str2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    tu tuVar = new tu(arrayList3.size() + arrayList2.size());
                    tuVar.addAll(arrayList2);
                    tuVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(tuVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                ((Notification.Builder) this.c).addPerson((String) obj3);
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle4 = i38Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                i38Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                x28 x28Var2 = (x28) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = x28Var2.a();
                Bundle bundle9 = x28Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", x28Var2.h);
                bundle8.putParcelable("actionIntent", x28Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, x28Var2.d);
                bundle8.putBundle("extras", bundle10);
                jq9[] jq9VarArr2 = x28Var2.c;
                if (jq9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[jq9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < jq9VarArr2.length) {
                        jq9 jq9Var = jq9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        jq9Var.getClass();
                        jq9[] jq9VarArr3 = jq9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", jq9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", jq9Var.b);
                        HashSet hashSet = jq9Var.c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList8 = new ArrayList<>(hashSet.size());
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList8.add((String) it.next());
                            }
                            bundle11.putStringArrayList("allowedDataTypes", arrayList8);
                        }
                        bundleArr[i12] = bundle11;
                        i11 = i12 + 1;
                        jq9VarArr2 = jq9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", x28Var2.e);
                bundle8.putInt("semanticAction", x28Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = i38Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                i38Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(i38Var.v);
            gk0.o((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            b36.h((Notification.Builder) this.c);
            b36.j((Notification.Builder) this.c);
            b36.k((Notification.Builder) this.c, i38Var.z);
            b36.l((Notification.Builder) this.c, i38Var.B);
            b36.i((Notification.Builder) this.c, i38Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(i38Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        wm8 wm8Var2 = (wm8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        wm8Var2.getClass();
                        hq.a(builder3, hq.G(wm8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                ue.x((Notification.Builder) this.c, i38Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                g38 g38Var = i38Var.E;
                if (g38Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = f38.a(g38Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = e38.a(g38Var);
                    }
                    ue.z(builder4, bubbleMetadata2);
                    gr6Var = i38Var.A;
                    if (gr6Var == null) {
                        ue.E((Notification.Builder) this.c, gr6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                ue.z(builder4, bubbleMetadata2);
                gr6Var = i38Var.A;
                if (gr6Var == null) {
                }
            }
        }
        i = 0;
        bubbleMetadata = null;
        if (i13 >= 28) {
        }
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
        }
    }

    public static void o(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // kf7
    public final boolean a() {
        return true;
    }

    @Override // kf7
    public final void b(e4b e4bVar, t7 t7Var) {
        this.a = e4bVar != null;
    }

    @Override // kf7
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // kf7
    public final boolean d() {
        return false;
    }

    @Override // x2e
    public final ArrayList e(t26 t26Var) {
        Bitmap createBitmap;
        if (((lee) this.e) == null) {
            zzb();
        }
        if (((lee) this.e) == null) {
            throw new st7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = t26Var.a;
        rjf.h(bitmap);
        int i = t26Var.d;
        int i2 = t26Var.b;
        int i3 = t26Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            lee leeVar = (lee) this.e;
            rjf.h(leeVar);
            m68 m68Var = new m68(createBitmap);
            Parcel R = leeVar.R();
            int i4 = d8e.a;
            R.writeStrongBinder(m68Var);
            R.writeInt(1);
            int r = nlf.r(R, 20293);
            nlf.q(R, 2, 4);
            R.writeInt(-1);
            nlf.s(R, r);
            Parcel T = leeVar.T(R, 1);
            i3f[] i3fVarArr = (i3f[]) T.createTypedArray(i3f.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (i3f i3fVar : i3fVarArr) {
                arrayList.add(new sy5(i3fVar.c, i3fVar.d, i3fVar.b, i3fVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new st7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // kf7
    public final boolean f() {
        return false;
    }

    @Override // kf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // kf7
    public final int getButtonsGlassBackgroundColor() {
        mo0 mo0Var = (mo0) ((p65) this.d).b;
        return mo0Var.a(mo0Var.e);
    }

    @Override // kf7
    public final zn0 getButtonsGlassColorProvider() {
        return (p65) this.d;
    }

    @Override // kf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // kf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // kf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // kf7
    public final zn0 getMenuGlassColorProvider() {
        return (p65) this.d;
    }

    @Override // kf7
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // kf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // kf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // kf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // kf7
    public final z6c getMenuResourcesProvider() {
        return ((q65) this.e).d;
    }

    @Override // kf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // kf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // kf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // kf7
    public final View getMenuView() {
        return null;
    }

    @Override // kf7
    public final e4b getOpenMenuOverlay() {
        if (this.a) {
            return (e4b) this.c;
        }
        return null;
    }

    @Override // kf7
    public final boolean h() {
        return true;
    }

    @Override // kf7
    public final boolean i() {
        return true;
    }

    @Override // kf7
    public final /* synthetic */ float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override // kf7
    public final boolean k() {
        return false;
    }

    @Override // kf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // kf7
    public final ho0 m(e4b e4bVar) {
        ho0 c = ((q65) this.e).c.e.c(e4bVar, null, false);
        c.q((p65) this.d);
        k09.s(c, cn.M(14.0f), 6.0f);
        return c;
    }

    @Override // kf7
    public final boolean n() {
        return false;
    }

    @Override // kf7
    public final void setMenuGlassFrostedProgress(float f2) {
        gb5 gb5Var = ((q65) this.e).c.f;
        if (gb5Var != null) {
            gb5Var.l(f2);
        }
        ((p65) this.d).a = f2;
    }

    @Override // x2e
    public final void zzb() {
        fxe okeVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lee) this.e) == null) {
            try {
                IBinder b = pz3.c(context, pz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = vpe.b;
                if (b == null) {
                    okeVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    okeVar = queryLocalInterface instanceof fxe ? (fxe) queryLocalInterface : new oke(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                lee Z = ((oke) okeVar).Z(new m68(context), (vdf) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                s98.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new st7("Failed to create legacy image labeler.", e);
            } catch (mz3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new st7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                s98.a(context);
                this.a = true;
            }
        }
    }

    @Override // x2e
    public final void zzc() {
        lee leeVar = (lee) this.e;
        if (leeVar != null) {
            try {
                leeVar.V(leeVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public o61(Context context, vy5 vy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new vdf(1, -1, vy5Var.a, 1);
        ac5.b.getClass();
        this.d = uc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public o61(rf4 rf4Var, gx4 gx4Var, kcc kccVar, ntf ntfVar, boolean z) {
        this.b = rf4Var;
        this.c = gx4Var;
        this.d = kccVar;
        this.e = ntfVar;
        this.a = z;
    }

    public o61(q65 q65Var, LinearLayout linearLayout, e4b e4bVar) {
        this.e = q65Var;
        this.d = new p65(che.m(q65Var.d));
        this.b = linearLayout;
        this.c = e4bVar;
    }
}
