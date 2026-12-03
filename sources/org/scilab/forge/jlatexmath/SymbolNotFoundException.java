package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class SymbolNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = -3005021333407670912L;

    public SymbolNotFoundException(String str) {
        super(en4.x("There's no symbol with the name '", str, "' defined in 'TeXSymbols.xml'!"));
    }
}
