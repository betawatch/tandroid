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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p41 implements ood {
    public static final u21 f = new u21();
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
    public p41(eu7 eu7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        li6 li6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = eu7Var;
        Context context = eu7Var.a;
        ArrayList arrayList3 = eu7Var.G;
        ArrayList arrayList4 = eu7Var.c;
        ArrayList arrayList5 = eu7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = tu5.a(context, eu7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = eu7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eu7Var.e).setContentText(eu7Var.f).setContentInfo(null).setContentIntent(eu7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(eu7Var.i).setProgress(eu7Var.n, eu7Var.o, eu7Var.p);
        IconCompat iconCompat = eu7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : zxe.a(iconCompat, context));
        builder.setSubText(eu7Var.m).setUsesChronometer(false).setPriority(eu7Var.j);
        ArrayList arrayList6 = eu7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            tt7 tt7Var = (tt7) obj;
            IconCompat a = tt7Var.a();
            byte b = tt7Var.f;
            boolean z = tt7Var.d;
            Bundle bundle = tt7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? zxe.a(a, context2) : context2, tt7Var.h, tt7Var.i);
            ig9[] ig9VarArr = tt7Var.c;
            if (ig9VarArr != null) {
                RemoteInput[] a2 = ig9.a(ig9VarArr);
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
                ji0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                to.A(builder2, b);
            }
            if (i7 >= 29) {
                es.r(builder2);
            }
            if (i7 >= 31) {
                vy.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", tt7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = eu7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(eu7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(eu7Var.t);
        ((Notification.Builder) this.c).setGroup(eu7Var.q);
        ((Notification.Builder) this.c).setSortKey(eu7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(eu7Var.r);
        this.a = eu7Var.C;
        ((Notification.Builder) this.c).setCategory(eu7Var.u);
        ((Notification.Builder) this.c).setColor(eu7Var.w);
        ((Notification.Builder) this.c).setVisibility(eu7Var.x);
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
                    jd8 jd8Var = (jd8) obj2;
                    CharSequence charSequence = jd8Var.a;
                    String str2 = jd8Var.c;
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
                    et etVar = new et(arrayList3.size() + arrayList2.size());
                    etVar.addAll(arrayList2);
                    etVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(etVar);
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
            Bundle bundle4 = eu7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                eu7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                tt7 tt7Var2 = (tt7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = tt7Var2.a();
                Bundle bundle9 = tt7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", tt7Var2.h);
                bundle8.putParcelable("actionIntent", tt7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, tt7Var2.d);
                bundle8.putBundle("extras", bundle10);
                ig9[] ig9VarArr2 = tt7Var2.c;
                if (ig9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[ig9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < ig9VarArr2.length) {
                        ig9 ig9Var = ig9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        ig9Var.getClass();
                        ig9[] ig9VarArr3 = ig9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", ig9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", ig9Var.b);
                        HashSet hashSet = ig9Var.c;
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
                        ig9VarArr2 = ig9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", tt7Var2.e);
                bundle8.putInt("semanticAction", tt7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = eu7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                eu7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(eu7Var.v);
            ji0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            tu5.h((Notification.Builder) this.c);
            tu5.j((Notification.Builder) this.c);
            tu5.k((Notification.Builder) this.c, eu7Var.z);
            tu5.l((Notification.Builder) this.c, eu7Var.B);
            tu5.i((Notification.Builder) this.c, eu7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(eu7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        jd8 jd8Var2 = (jd8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        jd8Var2.getClass();
                        to.a(builder3, to.G(jd8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                es.o((Notification.Builder) this.c, eu7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                cu7 cu7Var = eu7Var.E;
                if (cu7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = bu7.a(cu7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = au7.a(cu7Var);
                    }
                    es.q(builder4, bubbleMetadata2);
                    li6Var = eu7Var.A;
                    if (li6Var == null) {
                        es.u((Notification.Builder) this.c, li6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                es.q(builder4, bubbleMetadata2);
                li6Var = eu7Var.A;
                if (li6Var == null) {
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

    @Override // ood
    public final ArrayList a(lu5 lu5Var) {
        Bitmap createBitmap;
        if (((b0e) this.e) == null) {
            zzb();
        }
        if (((b0e) this.e) == null) {
            throw new bl7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = lu5Var.a;
        n4f.h(bitmap);
        int i = lu5Var.d;
        int i2 = lu5Var.b;
        int i3 = lu5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            b0e b0eVar = (b0e) this.e;
            n4f.h(b0eVar);
            ix7 ix7Var = new ix7(createBitmap);
            Parcel R = b0eVar.R();
            int i4 = utd.a;
            R.writeStrongBinder(ix7Var);
            R.writeInt(1);
            int r = q6f.r(R, 20293);
            q6f.q(R, 2, 4);
            R.writeInt(-1);
            q6f.s(R, r);
            Parcel T = b0eVar.T(R, 1);
            zoe[] zoeVarArr = (zoe[]) T.createTypedArray(zoe.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (zoe zoeVar : zoeVarArr) {
                arrayList.add(new kq5(zoeVar.c, zoeVar.d, zoeVar.b, zoeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new bl7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // ood
    public final void zzb() {
        wie e6eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((b0e) this.e) == null) {
            try {
                IBinder b = zu3.c(context, zu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = mbe.b;
                if (b == null) {
                    e6eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    e6eVar = queryLocalInterface instanceof wie ? (wie) queryLocalInterface : new e6e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                b0e Z = ((e6e) e6eVar).Z(new ix7(context), (oze) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                f08.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new bl7("Failed to create legacy image labeler.", e);
            } catch (wu3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new bl7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                f08.a(context);
                this.a = true;
            }
        }
    }

    @Override // ood
    public final void zzc() {
        b0e b0eVar = (b0e) this.e;
        if (b0eVar != null) {
            try {
                b0eVar.V(b0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public p41(Context context, nq5 nq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new oze(1, -1, nq5Var.a, 1);
        c45.b.getClass();
        this.d = v45.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public p41(ea4 ea4Var, mr4 mr4Var, h0c h0cVar, arf arfVar, boolean z) {
        this.b = ea4Var;
        this.c = mr4Var;
        this.d = h0cVar;
        this.e = arfVar;
        this.a = z;
    }
}
