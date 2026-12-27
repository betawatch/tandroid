// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g9g extends AsyncTask {
    public static final jr6 c = new jr6("FetchBitmapTask", null);
    public final csg a;
    public final iq2 b;

    public g9g(Context context, int i, int i2, iq2 iq2Var) {
        csg csgVar;
        this.b = iq2Var;
        Context applicationContext = context.getApplicationContext();
        hgf hgfVar = new hgf(this);
        jr6 jr6Var = ghf.a;
        try {
            bif b = ghf.b(applicationContext.getApplicationContext());
            h68 h68Var = new h68(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            csgVar = readInt >= 233700000 ? b.d0(h68Var, new h68(this), hgfVar, i, i2) : b.c0(new h68(this), hgfVar, i, i2);
        } catch (RemoteException | cu7 e) {
            ghf.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", bif.class.getSimpleName());
            csgVar = null;
        }
        this.a = csgVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        csg csgVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (csgVar = this.a) != null) {
            try {
                igg iggVar = (igg) csgVar;
                Parcel R = iggVar.R();
                sqf.c(R, uri);
                Parcel T = iggVar.T(R, 1);
                Bitmap bitmap = (Bitmap) sqf.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", csg.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        iq2 iq2Var = this.b;
        if (iq2Var != null) {
            off offVar = (off) iq2Var.f;
            if (offVar != null) {
                offVar.h(bitmap);
            }
            iq2Var.e = null;
        }
    }
}
