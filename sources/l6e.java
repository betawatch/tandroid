// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l6e extends AsyncTask {
    public static final mf6 c = new mf6("FetchBitmapTask", null);
    public final lpe a;
    public final jm2 b;

    public l6e(Context context, int i, int i2, jm2 jm2Var) {
        lpe lpeVar;
        this.b = jm2Var;
        Context applicationContext = context.getApplicationContext();
        hdd hddVar = new hdd(this);
        mf6 mf6Var = jed.a;
        try {
            efd b = jed.b(applicationContext.getApplicationContext());
            ws7 ws7Var = new ws7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            lpeVar = readInt >= 233700000 ? b.d0(ws7Var, new ws7(this), hddVar, i, i2) : b.c0(new ws7(this), hddVar, i, i2);
        } catch (RemoteException | hi7 e) {
            jed.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", efd.class.getSimpleName());
            lpeVar = null;
        }
        this.a = lpeVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        lpe lpeVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (lpeVar = this.a) != null) {
            try {
                ode odeVar = (ode) lpeVar;
                Parcel R = odeVar.R();
                xnd.c(R, uri);
                Parcel T = odeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) xnd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", lpe.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        jm2 jm2Var = this.b;
        if (jm2Var != null) {
            ncd ncdVar = (ncd) jm2Var.f;
            if (ncdVar != null) {
                ncdVar.b(bitmap);
            }
            jm2Var.e = null;
        }
    }
}
