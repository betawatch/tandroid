// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f8e extends AsyncTask {
    public static final rg6 c = new rg6("FetchBitmapTask", null);
    public final dre a;
    public final km2 b;

    public f8e(Context context, int i, int i2, km2 km2Var) {
        dre dreVar;
        this.b = km2Var;
        Context applicationContext = context.getApplicationContext();
        zed zedVar = new zed(this);
        rg6 rg6Var = bgd.a;
        try {
            wgd b = bgd.b(applicationContext.getApplicationContext());
            eu7 eu7Var = new eu7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            dreVar = readInt >= 233700000 ? b.d0(eu7Var, new eu7(this), zedVar, i, i2) : b.c0(new eu7(this), zedVar, i, i2);
        } catch (RemoteException | kj7 e) {
            bgd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", wgd.class.getSimpleName());
            dreVar = null;
        }
        this.a = dreVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        dre dreVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (dreVar = this.a) != null) {
            try {
                ife ifeVar = (ife) dreVar;
                Parcel R = ifeVar.R();
                ppd.c(R, uri);
                Parcel T = ifeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) ppd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", dre.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        km2 km2Var = this.b;
        if (km2Var != null) {
            fed fedVar = (fed) km2Var.f;
            if (fedVar != null) {
                fedVar.b(bitmap);
            }
            km2Var.e = null;
        }
    }
}
