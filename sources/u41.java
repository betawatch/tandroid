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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u41 implements tod {
    public static final z21 f = new z21();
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
    public u41(lu7 lu7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        qi6 qi6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = lu7Var;
        Context context = lu7Var.a;
        ArrayList arrayList3 = lu7Var.G;
        ArrayList arrayList4 = lu7Var.c;
        ArrayList arrayList5 = lu7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = yu5.a(context, lu7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = lu7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(lu7Var.e).setContentText(lu7Var.f).setContentInfo(null).setContentIntent(lu7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(lu7Var.i).setProgress(lu7Var.n, lu7Var.o, lu7Var.p);
        IconCompat iconCompat = lu7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : dye.a(iconCompat, context));
        builder.setSubText(lu7Var.m).setUsesChronometer(false).setPriority(lu7Var.j);
        ArrayList arrayList6 = lu7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            au7 au7Var = (au7) obj;
            IconCompat a = au7Var.a();
            byte b = au7Var.f;
            boolean z = au7Var.d;
            Bundle bundle = au7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? dye.a(a, context2) : context2, au7Var.h, au7Var.i);
            tg9[] tg9VarArr = au7Var.c;
            if (tg9VarArr != null) {
                RemoteInput[] a2 = tg9.a(tg9VarArr);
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
                oi0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                yo.A(builder2, b);
            }
            if (i7 >= 29) {
                js.r(builder2);
            }
            if (i7 >= 31) {
                az.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", au7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = lu7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(lu7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(lu7Var.t);
        ((Notification.Builder) this.c).setGroup(lu7Var.q);
        ((Notification.Builder) this.c).setSortKey(lu7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(lu7Var.r);
        this.a = lu7Var.C;
        ((Notification.Builder) this.c).setCategory(lu7Var.u);
        ((Notification.Builder) this.c).setColor(lu7Var.w);
        ((Notification.Builder) this.c).setVisibility(lu7Var.x);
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
                    qd8 qd8Var = (qd8) obj2;
                    CharSequence charSequence = qd8Var.a;
                    String str2 = qd8Var.c;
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
                    kt ktVar = new kt(arrayList3.size() + arrayList2.size());
                    ktVar.addAll(arrayList2);
                    ktVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(ktVar);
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
            Bundle bundle4 = lu7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                lu7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                au7 au7Var2 = (au7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = au7Var2.a();
                Bundle bundle9 = au7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", au7Var2.h);
                bundle8.putParcelable("actionIntent", au7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, au7Var2.d);
                bundle8.putBundle("extras", bundle10);
                tg9[] tg9VarArr2 = au7Var2.c;
                if (tg9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[tg9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < tg9VarArr2.length) {
                        tg9 tg9Var = tg9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        tg9Var.getClass();
                        tg9[] tg9VarArr3 = tg9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", tg9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", tg9Var.b);
                        HashSet hashSet = tg9Var.c;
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
                        tg9VarArr2 = tg9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", au7Var2.e);
                bundle8.putInt("semanticAction", au7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = lu7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                lu7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(lu7Var.v);
            oi0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            yu5.h((Notification.Builder) this.c);
            yu5.j((Notification.Builder) this.c);
            yu5.k((Notification.Builder) this.c, lu7Var.z);
            yu5.l((Notification.Builder) this.c, lu7Var.B);
            yu5.i((Notification.Builder) this.c, lu7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(lu7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        qd8 qd8Var2 = (qd8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        qd8Var2.getClass();
                        yo.a(builder3, yo.G(qd8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                js.o((Notification.Builder) this.c, lu7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                ju7 ju7Var = lu7Var.E;
                if (ju7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = iu7.a(ju7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = hu7.a(ju7Var);
                    }
                    js.q(builder4, bubbleMetadata2);
                    qi6Var = lu7Var.A;
                    if (qi6Var == null) {
                        js.u((Notification.Builder) this.c, qi6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                js.q(builder4, bubbleMetadata2);
                qi6Var = lu7Var.A;
                if (qi6Var == null) {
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

    @Override // tod
    public final ArrayList a(su5 su5Var) {
        Bitmap createBitmap;
        if (((f0e) this.e) == null) {
            zzb();
        }
        if (((f0e) this.e) == null) {
            throw new hl7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = su5Var.a;
        r4f.h(bitmap);
        int i = su5Var.d;
        int i2 = su5Var.b;
        int i3 = su5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            f0e f0eVar = (f0e) this.e;
            r4f.h(f0eVar);
            px7 px7Var = new px7(createBitmap);
            Parcel R = f0eVar.R();
            int i4 = ztd.a;
            R.writeStrongBinder(px7Var);
            R.writeInt(1);
            int r = u6f.r(R, 20293);
            u6f.q(R, 2, 4);
            R.writeInt(-1);
            u6f.s(R, r);
            Parcel T = f0eVar.T(R, 1);
            fpe[] fpeVarArr = (fpe[]) T.createTypedArray(fpe.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (fpe fpeVar : fpeVarArr) {
                arrayList.add(new rq5(fpeVar.c, fpeVar.d, fpeVar.b, fpeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new hl7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // tod
    public final void zzb() {
        bje j6eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((f0e) this.e) == null) {
            try {
                IBinder b = dv3.c(context, dv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = rbe.b;
                if (b == null) {
                    j6eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    j6eVar = queryLocalInterface instanceof bje ? (bje) queryLocalInterface : new j6e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                f0e Z = ((j6e) j6eVar).Z(new px7(context), (sze) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                m08.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new hl7("Failed to create legacy image labeler.", e);
            } catch (av3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new hl7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                m08.a(context);
                this.a = true;
            }
        }
    }

    @Override // tod
    public final void zzc() {
        f0e f0eVar = (f0e) this.e;
        if (f0eVar != null) {
            try {
                f0eVar.V(f0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public u41(Context context, uq5 uq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new sze(1, -1, uq5Var.a, 1);
        i45.b.getClass();
        this.d = b55.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public u41(ia4 ia4Var, or4 or4Var, o0c o0cVar, grf grfVar, boolean z) {
        this.b = ia4Var;
        this.c = or4Var;
        this.d = o0cVar;
        this.e = grfVar;
        this.a = z;
    }
}
