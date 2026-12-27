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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k61 implements qf7, nnf {
    public static final q41 f = new q41();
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
    public k61(r38 r38Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        cr6 cr6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = r38Var;
        Context context = r38Var.a;
        ArrayList arrayList3 = r38Var.G;
        ArrayList arrayList4 = r38Var.c;
        ArrayList arrayList5 = r38Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = w26.a(context, r38Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = r38Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(r38Var.e).setContentText(r38Var.f).setContentInfo(null).setContentIntent(r38Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(r38Var.i).setProgress(r38Var.n, r38Var.o, r38Var.p);
        IconCompat iconCompat = r38Var.h;
        builder.setLargeIcon(iconCompat == null ? null : gxg.a(iconCompat, context));
        builder.setSubText(r38Var.m).setUsesChronometer(false).setPriority(r38Var.j);
        ArrayList arrayList6 = r38Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            g38 g38Var = (g38) obj;
            IconCompat a = g38Var.a();
            byte b = g38Var.f;
            boolean z = g38Var.d;
            Bundle bundle = g38Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? gxg.a(a, context2) : context2, g38Var.h, g38Var.i);
            dr9[] dr9VarArr = g38Var.c;
            if (dr9VarArr != null) {
                RemoteInput[] a2 = dr9.a(dr9VarArr);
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
                dk0.n(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                fq.A(builder2, b);
            }
            if (i7 >= 29) {
                te.A(builder2);
            }
            if (i7 >= 31) {
                k00.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", g38Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = r38Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(r38Var.k);
        ((Notification.Builder) this.c).setLocalOnly(r38Var.t);
        ((Notification.Builder) this.c).setGroup(r38Var.q);
        ((Notification.Builder) this.c).setSortKey(r38Var.s);
        ((Notification.Builder) this.c).setGroupSummary(r38Var.r);
        this.a = r38Var.C;
        ((Notification.Builder) this.c).setCategory(r38Var.u);
        ((Notification.Builder) this.c).setColor(r38Var.w);
        ((Notification.Builder) this.c).setVisibility(r38Var.x);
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
                    sn8 sn8Var = (sn8) obj2;
                    CharSequence charSequence = sn8Var.a;
                    String str2 = sn8Var.c;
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
                    ru ruVar = new ru(arrayList3.size() + arrayList2.size());
                    ruVar.addAll(arrayList2);
                    ruVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(ruVar);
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
            Bundle bundle4 = r38Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                r38Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                g38 g38Var2 = (g38) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = g38Var2.a();
                Bundle bundle9 = g38Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", g38Var2.h);
                bundle8.putParcelable("actionIntent", g38Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, g38Var2.d);
                bundle8.putBundle("extras", bundle10);
                dr9[] dr9VarArr2 = g38Var2.c;
                if (dr9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[dr9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < dr9VarArr2.length) {
                        dr9 dr9Var = dr9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        dr9Var.getClass();
                        dr9[] dr9VarArr3 = dr9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", dr9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", dr9Var.b);
                        HashSet hashSet = dr9Var.c;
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
                        dr9VarArr2 = dr9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", g38Var2.e);
                bundle8.putInt("semanticAction", g38Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = r38Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                r38Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(r38Var.v);
            dk0.o((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            w26.h((Notification.Builder) this.c);
            w26.j((Notification.Builder) this.c);
            w26.k((Notification.Builder) this.c, r38Var.z);
            w26.l((Notification.Builder) this.c, r38Var.B);
            w26.i((Notification.Builder) this.c, r38Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(r38Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        sn8 sn8Var2 = (sn8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        sn8Var2.getClass();
                        fq.a(builder3, fq.G(sn8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                te.x((Notification.Builder) this.c, r38Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                p38 p38Var = r38Var.E;
                if (p38Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = o38.a(p38Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = n38.a(p38Var);
                    }
                    te.z(builder4, bubbleMetadata2);
                    cr6Var = r38Var.A;
                    if (cr6Var == null) {
                        te.E((Notification.Builder) this.c, cr6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                te.z(builder4, bubbleMetadata2);
                cr6Var = r38Var.A;
                if (cr6Var == null) {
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

    @Override // qf7
    public final boolean a() {
        return true;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        this.a = w4bVar != null;
    }

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // qf7
    public final boolean d() {
        return false;
    }

    @Override // nnf
    public final ArrayList e(p26 p26Var) {
        Bitmap createBitmap;
        if (((azf) this.e) == null) {
            zzb();
        }
        if (((azf) this.e) == null) {
            throw new cu7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = p26Var.a;
        g4h.h(bitmap);
        int i = p26Var.d;
        int i2 = p26Var.b;
        int i3 = p26Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            azf azfVar = (azf) this.e;
            g4h.h(azfVar);
            v68 v68Var = new v68(createBitmap);
            Parcel R = azfVar.R();
            int i4 = tsf.a;
            R.writeStrongBinder(v68Var);
            R.writeInt(1);
            int r = g6h.r(R, 20293);
            g6h.q(R, 2, 4);
            R.writeInt(-1);
            g6h.s(R, r);
            Parcel T = azfVar.T(R, 1);
            xng[] xngVarArr = (xng[]) T.createTypedArray(xng.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (xng xngVar : xngVarArr) {
                arrayList.add(new ny5(xngVar.c, xngVar.d, xngVar.b, xngVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new cu7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // qf7
    public final boolean f() {
        return false;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // qf7
    public final int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = (jo0) ((m65) this.d).b;
        return jo0Var.a(jo0Var.e);
    }

    @Override // qf7
    public final wn0 getButtonsGlassColorProvider() {
        return (m65) this.d;
    }

    @Override // qf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // qf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public final wn0 getMenuGlassColorProvider() {
        return (m65) this.d;
    }

    @Override // qf7
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // qf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // qf7
    public final krd getMenuResourcesProvider() {
        return ((n65) this.e).d;
    }

    @Override // qf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // qf7
    public final View getMenuView() {
        return null;
    }

    @Override // qf7
    public final w4b getOpenMenuOverlay() {
        if (this.a) {
            return (w4b) this.c;
        }
        return null;
    }

    @Override // qf7
    public final boolean h() {
        return true;
    }

    @Override // qf7
    public final boolean i() {
        return true;
    }

    @Override // qf7
    public final /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override // qf7
    public final boolean k() {
        return false;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        eo0 c = ((n65) this.e).c.e.c(w4bVar, null, false);
        c.q((m65) this.d);
        g19.s(c, an.M(14.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    @Override // qf7
    public final void setMenuGlassFrostedProgress(float f2) {
        cb5 cb5Var = ((n65) this.e).c.f;
        if (cb5Var != null) {
            cb5Var.l(f2);
        }
        ((m65) this.d).a = f2;
    }

    @Override // nnf
    public final void zzb() {
        uhg d5gVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((azf) this.e) == null) {
            try {
                IBinder b = lz3.c(context, lz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = kag.b;
                if (b == null) {
                    d5gVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    d5gVar = queryLocalInterface instanceof uhg ? (uhg) queryLocalInterface : new d5g(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                azf Z = ((d5g) d5gVar).Z(new v68(context), (kyg) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                la8.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new cu7("Failed to create legacy image labeler.", e);
            } catch (iz3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new cu7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                la8.a(context);
                this.a = true;
            }
        }
    }

    @Override // nnf
    public final void zzc() {
        azf azfVar = (azf) this.e;
        if (azfVar != null) {
            try {
                azfVar.V(azfVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public k61(Context context, qy5 qy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new kyg(1, -1, qy5Var.a, 1);
        xb5.b.getClass();
        this.d = rc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public k61(mf4 mf4Var, cx4 cx4Var, ywd ywdVar, ceh cehVar, boolean z) {
        this.b = mf4Var;
        this.c = cx4Var;
        this.d = ywdVar;
        this.e = cehVar;
        this.a = z;
    }

    public k61(n65 n65Var, LinearLayout linearLayout, w4b w4bVar) {
        this.e = n65Var;
        this.d = new m65(r1g.m(n65Var.d));
        this.b = linearLayout;
        this.c = w4bVar;
    }
}
