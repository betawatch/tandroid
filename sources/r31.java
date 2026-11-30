// default package

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r31 implements djd {
    public static final w11 f = new w11();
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
    public r31(rp7 rp7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        df6 df6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = rp7Var;
        Context context = rp7Var.a;
        ArrayList arrayList3 = rp7Var.G;
        ArrayList arrayList4 = rp7Var.c;
        ArrayList arrayList5 = rp7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = pr5.a(context, rp7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = rp7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(rp7Var.e).setContentText(rp7Var.f).setContentInfo(null).setContentIntent(rp7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(rp7Var.i).setProgress(rp7Var.n, rp7Var.o, rp7Var.p);
        IconCompat iconCompat = rp7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : gse.a(iconCompat, context));
        builder.setSubText(rp7Var.m).setUsesChronometer(false).setPriority(rp7Var.j);
        ArrayList arrayList6 = rp7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            gp7 gp7Var = (gp7) obj;
            IconCompat a = gp7Var.a();
            byte b = gp7Var.f;
            boolean z = gp7Var.d;
            Bundle bundle = gp7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? gse.a(a, context2) : context2, gp7Var.h, gp7Var.i);
            bc9[] bc9VarArr = gp7Var.c;
            if (bc9VarArr != null) {
                RemoteInput[] a2 = bc9.a(bc9VarArr);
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
                lh0.l(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                fo.A(builder2, b);
            }
            if (i7 >= 29) {
                rr.r(builder2);
            }
            if (i7 >= 31) {
                yz.t(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", gp7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = rp7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(rp7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(rp7Var.t);
        ((Notification.Builder) this.c).setGroup(rp7Var.q);
        ((Notification.Builder) this.c).setSortKey(rp7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(rp7Var.r);
        this.a = rp7Var.C;
        ((Notification.Builder) this.c).setCategory(rp7Var.u);
        ((Notification.Builder) this.c).setColor(rp7Var.w);
        ((Notification.Builder) this.c).setVisibility(rp7Var.x);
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
                    z88 z88Var = (z88) obj2;
                    CharSequence charSequence = z88Var.a;
                    String str2 = z88Var.c;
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
                    rs rsVar = new rs(arrayList3.size() + arrayList2.size());
                    rsVar.addAll(arrayList2);
                    rsVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(rsVar);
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
            Bundle bundle4 = rp7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                rp7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                gp7 gp7Var2 = (gp7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = gp7Var2.a();
                Bundle bundle9 = gp7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", gp7Var2.h);
                bundle8.putParcelable("actionIntent", gp7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, gp7Var2.d);
                bundle8.putBundle("extras", bundle10);
                bc9[] bc9VarArr2 = gp7Var2.c;
                if (bc9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[bc9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < bc9VarArr2.length) {
                        bc9 bc9Var = bc9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        bc9Var.getClass();
                        bc9[] bc9VarArr3 = bc9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", bc9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", bc9Var.b);
                        HashSet hashSet = bc9Var.c;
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
                        bc9VarArr2 = bc9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", gp7Var2.e);
                bundle8.putInt("semanticAction", gp7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = rp7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                rp7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(rp7Var.v);
            lh0.m((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            pr5.h((Notification.Builder) this.c);
            pr5.j((Notification.Builder) this.c);
            pr5.k((Notification.Builder) this.c, rp7Var.z);
            pr5.l((Notification.Builder) this.c, rp7Var.B);
            pr5.i((Notification.Builder) this.c, rp7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(rp7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        z88 z88Var2 = (z88) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        z88Var2.getClass();
                        fo.a(builder3, fo.G(z88Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                rr.o((Notification.Builder) this.c, rp7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                pp7 pp7Var = rp7Var.E;
                if (pp7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = op7.a(pp7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = np7.a(pp7Var);
                    }
                    rr.q(builder4, bubbleMetadata2);
                    df6Var = rp7Var.A;
                    if (df6Var == null) {
                        rr.u((Notification.Builder) this.c, df6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                rr.q(builder4, bubbleMetadata2);
                df6Var = rp7Var.A;
                if (df6Var == null) {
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

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // djd
    public final ArrayList a(ir5 ir5Var) {
        Bitmap createBitmap;
        if (((qud) this.e) == null) {
            zzb();
        }
        if (((qud) this.e) == null) {
            throw new sh7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = ir5Var.a;
        vye.h(bitmap);
        int i = ir5Var.d;
        int i2 = ir5Var.b;
        int i3 = ir5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            qud qudVar = (qud) this.e;
            vye.h(qudVar);
            ws7 ws7Var = new ws7(createBitmap);
            Parcel R = qudVar.R();
            int i4 = jod.a;
            R.writeStrongBinder(ws7Var);
            R.writeInt(1);
            int r = a1f.r(R, 20293);
            a1f.q(R, 2, 4);
            R.writeInt(-1);
            a1f.s(R, r);
            Parcel T = qudVar.T(R, 1);
            qje[] qjeVarArr = (qje[]) T.createTypedArray(qje.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (qje qjeVar : qjeVarArr) {
                arrayList.add(new hn5(qjeVar.c, qjeVar.d, qjeVar.b, qjeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new sh7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // djd
    public final void zzb() {
        lde t0eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((qud) this.e) == null) {
            try {
                IBinder b = ft3.c(context, ft3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = b6e.b;
                if (b == null) {
                    t0eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    t0eVar = queryLocalInterface instanceof lde ? (lde) queryLocalInterface : new t0e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                qud Z = ((t0e) t0eVar).Z(new ws7(context), (eue) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                vv7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new sh7("Failed to create legacy image labeler.", e);
            } catch (ct3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new sh7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                vv7.a(context);
                this.a = true;
            }
        }
    }

    @Override // djd
    public final void zzc() {
        qud qudVar = (qud) this.e;
        if (qudVar != null) {
            try {
                qudVar.V(qudVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public r31(Context context, kn5 kn5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new eue(1, -1, kn5Var.a, 1);
        g15.b.getClass();
        this.d = z15.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public r31(n84 n84Var, ip4 ip4Var, kvb kvbVar, rlf rlfVar, boolean z) {
        this.b = n84Var;
        this.c = ip4Var;
        this.d = kvbVar;
        this.e = rlfVar;
        this.a = z;
    }
}
