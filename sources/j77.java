// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j77 extends gn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ k77 r;

    public j77(k77 k77Var) {
        this.r = k77Var;
        Context context = k77Var.n;
        this.d = LayoutInflater.from(context);
        this.e = nff.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = nff.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = nff.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = nff.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        k77 k77Var = this.r;
        arrayList.add(new h77(k77Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = k77Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new h77((h87) obj));
        }
        f();
    }

    @Override // gn9
    public final int b() {
        return this.c.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((h77) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        h77 h77Var = (h77) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((g77) co9Var).v.setText(h77Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        i77 i77Var = (i77) co9Var;
        h87 h87Var = (h87) h77Var.a;
        View view = i77Var.v;
        view.setVisibility(0);
        i77Var.x.setVisibility(4);
        view.setOnClickListener(new rh3(i77Var, h87Var, b));
        i77Var.y.setText(h87Var.d);
        ImageView imageView = i77Var.w;
        j77 j77Var = i77Var.z;
        Uri uri = h87Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(j77Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = h87Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? h87Var.e() ? j77Var.n : j77Var.e : j77Var.h : j77Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new i77(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            wzb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        g77 g77Var = new g77(inflate);
        g77Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return g77Var;
    }
}
