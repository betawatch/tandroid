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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j61 implements cf7, ylf {
    public static final p41 f = new p41();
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
    public j61(d38 d38Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        ar6 ar6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = d38Var;
        Context context = d38Var.a;
        ArrayList arrayList3 = d38Var.G;
        ArrayList arrayList4 = d38Var.c;
        ArrayList arrayList5 = d38Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = u26.a(context, d38Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = d38Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(d38Var.e).setContentText(d38Var.f).setContentInfo(null).setContentIntent(d38Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(d38Var.i).setProgress(d38Var.n, d38Var.o, d38Var.p);
        IconCompat iconCompat = d38Var.h;
        builder.setLargeIcon(iconCompat == null ? null : svg.a(iconCompat, context));
        builder.setSubText(d38Var.m).setUsesChronometer(false).setPriority(d38Var.j);
        ArrayList arrayList6 = d38Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            s28 s28Var = (s28) obj;
            IconCompat a = s28Var.a();
            byte b = s28Var.f;
            boolean z = s28Var.d;
            Bundle bundle = s28Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? svg.a(a, context2) : context2, s28Var.h, s28Var.i);
            eq9[] eq9VarArr = s28Var.c;
            if (eq9VarArr != null) {
                RemoteInput[] a2 = eq9.a(eq9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", s28Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = d38Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(d38Var.k);
        ((Notification.Builder) this.c).setLocalOnly(d38Var.t);
        ((Notification.Builder) this.c).setGroup(d38Var.q);
        ((Notification.Builder) this.c).setSortKey(d38Var.s);
        ((Notification.Builder) this.c).setGroupSummary(d38Var.r);
        this.a = d38Var.C;
        ((Notification.Builder) this.c).setCategory(d38Var.u);
        ((Notification.Builder) this.c).setColor(d38Var.w);
        ((Notification.Builder) this.c).setVisibility(d38Var.x);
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
                    sm8 sm8Var = (sm8) obj2;
                    CharSequence charSequence = sm8Var.a;
                    String str2 = sm8Var.c;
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
            Bundle bundle4 = d38Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                d38Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                s28 s28Var2 = (s28) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = s28Var2.a();
                Bundle bundle9 = s28Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", s28Var2.h);
                bundle8.putParcelable("actionIntent", s28Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, s28Var2.d);
                bundle8.putBundle("extras", bundle10);
                eq9[] eq9VarArr2 = s28Var2.c;
                if (eq9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[eq9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < eq9VarArr2.length) {
                        eq9 eq9Var = eq9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        eq9Var.getClass();
                        eq9[] eq9VarArr3 = eq9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", eq9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", eq9Var.b);
                        HashSet hashSet = eq9Var.c;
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
                        eq9VarArr2 = eq9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", s28Var2.e);
                bundle8.putInt("semanticAction", s28Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = d38Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                d38Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(d38Var.v);
            dk0.o((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            u26.h((Notification.Builder) this.c);
            u26.j((Notification.Builder) this.c);
            u26.k((Notification.Builder) this.c, d38Var.z);
            u26.l((Notification.Builder) this.c, d38Var.B);
            u26.i((Notification.Builder) this.c, d38Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(d38Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        sm8 sm8Var2 = (sm8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        sm8Var2.getClass();
                        fq.a(builder3, fq.G(sm8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                te.x((Notification.Builder) this.c, d38Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                b38 b38Var = d38Var.E;
                if (b38Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = a38.a(b38Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = z28.a(b38Var);
                    }
                    te.z(builder4, bubbleMetadata2);
                    ar6Var = d38Var.A;
                    if (ar6Var == null) {
                        te.E((Notification.Builder) this.c, ar6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                te.z(builder4, bubbleMetadata2);
                ar6Var = d38Var.A;
                if (ar6Var == null) {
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

    @Override // cf7
    public final boolean a() {
        return true;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        this.a = x3bVar != null;
    }

    @Override // cf7
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // cf7
    public final boolean d() {
        return false;
    }

    @Override // ylf
    public final ArrayList e(n26 n26Var) {
        Bitmap createBitmap;
        if (((lxf) this.e) == null) {
            zzb();
        }
        if (((lxf) this.e) == null) {
            throw new ot7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = n26Var.a;
        t2h.h(bitmap);
        int i = n26Var.d;
        int i2 = n26Var.b;
        int i3 = n26Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            lxf lxfVar = (lxf) this.e;
            t2h.h(lxfVar);
            h68 h68Var = new h68(createBitmap);
            Parcel R = lxfVar.R();
            int i4 = erf.a;
            R.writeStrongBinder(h68Var);
            R.writeInt(1);
            int r = s4h.r(R, 20293);
            s4h.q(R, 2, 4);
            R.writeInt(-1);
            s4h.s(R, r);
            Parcel T = lxfVar.T(R, 1);
            img[] imgVarArr = (img[]) T.createTypedArray(img.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (img imgVar : imgVarArr) {
                arrayList.add(new ly5(imgVar.c, imgVar.d, imgVar.b, imgVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new ot7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // cf7
    public final boolean f() {
        return false;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // cf7
    public final int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = (jo0) ((l65) this.d).b;
        return jo0Var.a(jo0Var.e);
    }

    @Override // cf7
    public final wn0 getButtonsGlassColorProvider() {
        return (l65) this.d;
    }

    @Override // cf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // cf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // cf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // cf7
    public final wn0 getMenuGlassColorProvider() {
        return (l65) this.d;
    }

    @Override // cf7
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // cf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // cf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // cf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // cf7
    public final bqd getMenuResourcesProvider() {
        return ((m65) this.e).d;
    }

    @Override // cf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // cf7
    public final View getMenuView() {
        return null;
    }

    @Override // cf7
    public final x3b getOpenMenuOverlay() {
        if (this.a) {
            return (x3b) this.c;
        }
        return null;
    }

    @Override // cf7
    public final boolean h() {
        return true;
    }

    @Override // cf7
    public final boolean i() {
        return true;
    }

    @Override // cf7
    public final /* synthetic */ float j(RectF rectF) {
        cz6.a(this, rectF);
        return 0.0f;
    }

    @Override // cf7
    public final boolean k() {
        return false;
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        eo0 c = ((m65) this.e).c.e.c(x3bVar, null, false);
        c.q((l65) this.d);
        g09.s(c, an.M(14.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return false;
    }

    @Override // cf7
    public final void setMenuGlassFrostedProgress(float f2) {
        bb5 bb5Var = ((m65) this.e).c.f;
        if (bb5Var != null) {
            bb5Var.l(f2);
        }
        ((l65) this.d).a = f2;
    }

    @Override // ylf
    public final void zzb() {
        fgg o3gVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lxf) this.e) == null) {
            try {
                IBinder b = kz3.c(context, kz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = w8g.b;
                if (b == null) {
                    o3gVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    o3gVar = queryLocalInterface instanceof fgg ? (fgg) queryLocalInterface : new o3g(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                lxf Z = ((o3g) o3gVar).Z(new h68(context), (vwg) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                n98.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new ot7("Failed to create legacy image labeler.", e);
            } catch (hz3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new ot7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                n98.a(context);
                this.a = true;
            }
        }
    }

    @Override // ylf
    public final void zzc() {
        lxf lxfVar = (lxf) this.e;
        if (lxfVar != null) {
            try {
                lxfVar.V(lxfVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public j61(Context context, oy5 oy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new vwg(1, -1, oy5Var.a, 1);
        wb5.b.getClass();
        this.d = qc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public j61(lf4 lf4Var, bx4 bx4Var, lvd lvdVar, nch nchVar, boolean z) {
        this.b = lf4Var;
        this.c = bx4Var;
        this.d = lvdVar;
        this.e = nchVar;
        this.a = z;
    }

    public j61(m65 m65Var, LinearLayout linearLayout, x3b x3bVar) {
        this.e = m65Var;
        this.d = new l65(d0g.m(m65Var.d));
        this.b = linearLayout;
        this.c = x3bVar;
    }
}
