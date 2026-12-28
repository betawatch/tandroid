// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class fhc extends TLObject {
    public int flags;
    public File local;
    public boolean part;
    public boolean rtl;
    public String url;
    public boolean v2;
    public int views;
    public boolean web;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static fhc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_pagePart_layer67;
        switch (i) {
            case TL_iv.TL_pagePart_layer67.constructor /* -1913754556 */:
                tL_pagePart_layer67 = new TL_iv.TL_pagePart_layer67();
                break;
            case TL_iv.TL_pagePart_layer82.constructor /* -1908433218 */:
                tL_pagePart_layer67 = new TL_iv.TL_pagePart_layer82();
                break;
            case shc.constructor /* -1738178803 */:
                tL_pagePart_layer67 = new shc();
                break;
            case -1366746132:
                tL_pagePart_layer67 = new thc();
                break;
            case TL_iv.TL_pageFull_layer67.constructor /* -677274263 */:
                tL_pagePart_layer67 = new TL_iv.TL_pageFull_layer67();
                break;
            case TL_iv.TL_page_layer88.constructor /* -241590104 */:
                tL_pagePart_layer67 = new TL_iv.TL_page_layer88();
                break;
            case TL_iv.TL_pageFull_layer82.constructor /* 1433323434 */:
                tL_pagePart_layer67 = new TL_iv.TL_pageFull_layer82();
                break;
            default:
                tL_pagePart_layer67 = null;
                break;
        }
        return (fhc) TLObject.TLdeserialize("Page", tL_pagePart_layer67, inputSerializedData, i, z);
    }
}
