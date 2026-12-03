package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        di2 di2Var = new di2();
        di2Var.a = new ArrayList();
        di2Var.g = new bm6();
        di2Var.h = new bm6();
        di2Var.b = applicationContext;
        wtb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        di2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            di2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        di2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || di2Var.d == null;
        return di2Var;
    }
}
